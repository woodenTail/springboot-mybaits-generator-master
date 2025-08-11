package excelDataExport;


import org.apache.poi.hssf.usermodel.*;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataAnalysisExcelUtils {

    public static void excelDownload(HttpServletResponse response,
                                     String fileName,
                                     List<List<String>> companySubmitList,
                                     List<String> headerList) throws IOException {
        //声明一个工作簿
        HSSFWorkbook workBook = new HSSFWorkbook();
        //生成一个表格
        HSSFSheet sheet = workBook.createSheet();

        for(int i = 0; i < headerList.size(); i ++){
            sheet.setColumnWidth(i, 15 * 256);
        }

        //创建第一行表头
        HSSFRow headRow = sheet.createRow(0);
        headRow.setHeight((short) 500);//设置表头高度
        sheet.setDefaultRowHeight((short) 300);//设置其他行默认高度

        //设置字体水平垂直居中
        HSSFCellStyle cellStyle = workBook.createCellStyle();
        cellStyle.setAlignment(HorizontalAlignment.CENTER);
        cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

        //设置字体样式
        HSSFFont font = workBook.createFont();
        font.setBold(true);//粗体显示
        font.setFontHeightInPoints((short) 12);
        cellStyle.setFont(font);

        //遍历添加表头
        for (int i = 0; i < headerList.size(); i++) {
            //创建一个单元格
            HSSFCell cell = headRow.createCell(i);
            cell.setCellStyle(cellStyle);//添加单元格样式
            //创建一个内容对象
            HSSFRichTextString text = new HSSFRichTextString(headerList.get(i));
            //将内容对象的文字内容写入到单元格中
            cell.setCellValue(text);
        }

        for (int i = 0; i < companySubmitList.size(); i++) {
            //添加一行样板数据
            HSSFRow firstRow = sheet.createRow(i + 1);
            firstRow.setHeight((short) 300);//设置样板数据行高度
            List<String> data = companySubmitList.get(i);
            for(int j = 0; j < data.size(); j++){
                //创建一个单元格
                HSSFCell cell = firstRow.createCell(j);
                //创建一个内容对象
                HSSFRichTextString text = new HSSFRichTextString(data.get(j));
                //将内容对象的文字内容写入到单元格中
                cell.setCellValue(text);
            }
        }


        OutputStream output;
        //准备将Excel的输出流通过response输出到页面下载
        //八进制输出流
        response.setContentType("application/vnd.ms-excel;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        //这后面可以设置导出Excel的名称，此例中名为student.xls
        response.setHeader("Content-disposition", "attachment;filename=" + new String(fileName.getBytes("utf-8"), "ISO-8859-1") + ".xls");
        //刷新缓冲
        response.flushBuffer();
        //workbook将Excel写入到response的输出流中，供页面下载
        output = response.getOutputStream();
        workBook.write(output);
        output.close();
    }

    public static List<Map<String,Object>> readQuestionExcel(String excelPath) throws IOException, InvalidFormatException {
        File excel = new File(excelPath);
        List<String> headerArr = new ArrayList<>();
        if (excel.isFile() && excel.exists()) {   //判断文件是否存在

            String[] pathArr = excelPath.split("\\.");
            String fileType = "";
            if(pathArr.length > 0){
                fileType = pathArr[pathArr.length-1].toLowerCase();
            }
            Workbook wb = null;
            //根据文件后缀（xls/xlsx）进行判断
            if ("xls".equals(fileType)) {
                FileInputStream fis = new FileInputStream(excel);   //文件流对象
                wb = new HSSFWorkbook(fis);
            } else if ("xlsx".equals(fileType)) {
                wb = new XSSFWorkbook(excel);
            } else {
                System.out.println("此文件不是Excel文件");
            }


            //开始解析
            Sheet sheet = wb.getSheetAt(0);     //读取sheet 0

            //int firstRowIndex = sheet.getFirstRowNum()+1;   //第一行是列名，所以不读
            int firstRowIndex = sheet.getFirstRowNum();
            int lastRowIndex = sheet.getLastRowNum();
//            System.out.println("firstRowIndex: " + firstRowIndex);
//            System.out.println("lastRowIndex: " + lastRowIndex);

            List<Map<String,Object>> valueList = new ArrayList<>();
            for (int rIndex = 3; rIndex <= lastRowIndex; rIndex++) {   //遍历行
                List<String> list = new ArrayList<>();
                Map<String,Object> columnValueMap = new HashMap<>();
//                System.out.println("rIndex: " + rIndex);
                Row row = sheet.getRow(rIndex);
                if (row != null) {
                    int firstCellIndex = row.getFirstCellNum();
                    int lastCellIndex = row.getLastCellNum();
                    for (int cIndex = firstCellIndex; cIndex < lastCellIndex; cIndex++) {   //遍历列
                        Cell cell = row.getCell(cIndex);
                        if (cell != null) {
                            System.out.println(cell.toString());
//                            headerArr.add(cell.toString());
                            list.add(cell.toString());
                        }else{
                            list.add("");
                        }
                    }
//                    System.out.println("list:" + list.size());
//                    saveQuestion(list);
                    columnValueMap.put("id",list.get(0)+"12345");
                    columnValueMap.put("type",list.get(11));
                    columnValueMap.put("major",list.get(4));
                    columnValueMap.put("content",list.get(12));
                    String[] option = list.get(13).split("\\$;\\$");
                    if(option.length>=1){
                        columnValueMap.put("option_a",option[0]);
                    }else{
                        columnValueMap.put("option_a","");
                    }
                    if(option.length>=2){
                        columnValueMap.put("option_b",option[1]);
                    }else{
                        columnValueMap.put("option_b","");
                    }
                    if(option.length>=3){
                        columnValueMap.put("option_c",option[2]);
                    }else{
                        columnValueMap.put("option_c","");
                    }
                    if(option.length>=4){
                        columnValueMap.put("option_d",option[3]);
                    }else{
                        columnValueMap.put("option_d","");
                    }
                    if(option.length>=5){
                        columnValueMap.put("option_e",option[4]);
                    }else{
                        columnValueMap.put("option_e","");
                    }
                    if(option.length>=6){
                        columnValueMap.put("option_f",option[5]);
                    }else{
                        columnValueMap.put("option_f","");
                    }
                    columnValueMap.put("answer",list.get(14));
                    columnValueMap.put("analysis",list.get(16));

                    valueList.add(columnValueMap);
                }
//                break;
            }
            System.out.println(valueList);
            System.out.println(valueList.size());
            return valueList;
        } else {
            throw new IOException("文件不存在");
        }
    }

    public static void saveQuestion(List<String> list){
        String UTR = "jdbc:mysql://47.104.25.236:43306/icac?allowMultiQueries=true&serverTimezone=GMT%2B8&useUnicode=true&characterEncoding=utf-8&useSSL=false&allowMultiQueries=true";
        String name = "root";
        String Password = "sjftSQL@123456";
        String sql = "insert into xxqj_question_bank (id,type,major,content,option_a,option_b,option_c,option_d,option_e,option_f,answer,analysis)" +
                   " values (?,?,?,?,?,?,?,?,?,?,?,?)";
        try{//加载驱动
            Class.forName("com.mysql.cj.jdbc.Driver");//加载驱动
            Connection con = DriverManager.getConnection(UTR,name,Password);//创建连接对象
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, list.get(0)+"123");
            ps.setString(2, list.get(11));
            ps.setString(3, list.get(4));
            ps.setString(4, list.get(12));
            String[] option = list.get(13).split("\\$;\\$");
            if(option.length>=1){
                ps.setString(5, option[0]);
            }else{
                ps.setString(5, "");
            }
            if(option.length>=2){
                ps.setString(6, option[1]);
            }else{
                ps.setString(6, "");
            }
            if(option.length>=3){
                ps.setString(7, option[2]);
            }else{
                ps.setString(7, "");
            }
            if(option.length>=4){
                ps.setString(8, option[3]);
            }else{
                ps.setString(8, "");
            }
            if(option.length>=5){
                ps.setString(9, option[4]);
            }else{
                ps.setString(9, "");
            }
            if(option.length>=6){
                ps.setString(10, option[5]);
            }else{
                ps.setString(10, "");
            }
            ps.setString(11, list.get(14));
            ps.setString(12, list.get(16));

//            Statement statement = coon.createStatement();//创建语句对象
//            System.out.println(statement.execute(""));
            ps.execute();
            con.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws IOException, InvalidFormatException {
//        readExcel("D:\\LZL\\智慧助廉\\党风廉政常识\\党的作风建设模块\\管理与技术人员应知应会达标测评知识题库开发工具（党的作风建设）.xlsx");
//        String s = "fdaf$;$sdsad";
//        String[] srr = s.split("\\$;\\$");
//        System.out.println(srr.length);

//        Date date = new Date();//获取当前的日期  2020-11-04 11:04:11
//        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");//设置日期格式
//        String str = df.format(date);//获取String类型的时间

        DecimalFormat df=new DecimalFormat("0.00");//设置保留位
        float a=  10 - Float.parseFloat(df.format((float)2/3));
        System.out.println(a);
        int b = Math.round(a);
        System.out.println("正数：Math.round(10.68) = " + b);
//        readQuestionExcel("D:\\zhjj\\uploadPath\\upload\\2020\\11\\09\\管理与技术人员应知应会达标测评知识题库开发工具（党的作风建设）.xlsx");
    }
}
