package tecent.map;

import com.alibaba.fastjson.JSONObject;

import java.util.HashMap;
import java.util.Map;

/**
 * 逆地址解析工具类
 */
public class ReverseAddressResolutionUtil {

    /**
     *   url: https://apis.map.qq.com/ws/geocoder/v1/()经纬度解析地点
     *   key: GLOBZ-EONKS-UXLOY-6EQHS-EWAFF-XTFQ7
     */
    private String url = "https://apis.map.qq.com/ws/geocoder/v1/";
    private String key = "GLOBZ-EONKS-UXLOY-6EQHS-EWAFF-XTFQ7";
    /**
     * 解析
     * @param key 腾讯地图 KEY
     * @param url 请求地址
     * @param coordinate 坐标(lat,lng)
     * @return 返回坐标地址
     */
    public static Map<String, Object> analysis(String key, String url, String coordinate) {

        String sb = "key=" + key + "&location=" + coordinate;
        String callBack = HttpUtils.sendGet(url, sb);
        JSONObject jsonObject = JSONObject.parseObject(callBack);
        int status = Integer.parseInt(jsonObject.get("status").toString());
        Map<String, Object> resultMap = new HashMap<>();
        if (status == 0) {
            JSONObject result = jsonObject.getJSONObject("result");
            resultMap.put("status", status);
            resultMap.put("address", result.get("address").toString());
        } else {
            resultMap.put("status", status);
            resultMap.put("message", jsonObject.get("message").toString());
        }
        return resultMap;
    }

    public static Map<String, Object> analysisDynamicParam(String key, String url, Map<String,String> params) {

        StringBuffer sb = new StringBuffer();

        for(String item : params.keySet()){
            String value = params.get(item);
            sb.append("&").append(item).append("=").append(value);
        }
        String p = "key=" + key + sb.toString();
        System.out.println("p:" + p);
        String callBack = HttpUtils.sendGet(url, p);
        JSONObject jsonObject = JSONObject.parseObject(callBack);
        int status = Integer.parseInt(jsonObject.get("status").toString());
        Map<String, Object> resultMap = new HashMap<>();
//        if (status == 0) {
//            JSONObject result = jsonObject.getJSONObject("result");
//            resultMap.put("status", status);
//            resultMap.put("address", result.get("address").toString());
//        } else {
//            resultMap.put("status", status);
//            resultMap.put("message", jsonObject.get("message").toString());
//        }
        return resultMap;
    }

    public static void main(String[] args) {
        /**
         * 经纬度逆解析
         * 103.869255,36.051305
         */
//        String coodinate = "36.051305,103.869255";
//        String url = "https://apis.map.qq.com/ws/geocoder/v1/";
//        String key = "GLOBZ-EONKS-UXLOY-6EQHS-EWAFF-XTFQ7";
//        Map<String, Object> resultMap = ReverseAddressResolutionUtil.analysis(key,url,coodinate);


        /**
         * 经纬度附近500米搜索
         */
//        String coodinate = "36.051305,103.869255";
//        String url = "https://apis.map.qq.com/ws/place/v1/search";
//        String key = "GLOBZ-EONKS-UXLOY-6EQHS-EWAFF-XTFQ7";
//        Map<String,String> params = new HashMap<>();
////        params.put("coodinate",coodinate);
//        params.put("boundary","nearby(36.051305,103.869255,500)");
//        params.put("keyword","酒店");
//        params.put("page_size","24");
//        params.put("orderby","_distance");
//        Map<String, Object> resultMap = ReverseAddressResolutionUtil.analysisDynamicParam(key,url,params);
        /**
         * 103.802969,36.069723
         * 经纬度逆解析,返回周围相关地址
         */
//        String coodinate = "36.069723,103.802969";
//        String url = "https://apis.map.qq.com/ws/geocoder/v1/";
//        String key = "GLOBZ-EONKS-UXLOY-6EQHS-EWAFF-XTFQ7";
//        Map<String,String> params = new HashMap<>();
//        params.put("location",coodinate);
//        params.put("get_poi","1");
//        params.put("poi_options","address_format=short;radius=500;page_size=20;page_index=3");
//        Map<String, Object> resultMap = ReverseAddressResolutionUtil.analysisDynamicParam(key,url,params);

        /**
         * 预计路线
         */
        String coodinate = "103.783062,36.066178";
        String from = "36.078139,103.800813";
        String to = "36.066178,103.783062";
        String url = "https://apis.map.qq.com/ws/direction/v1/driving/";
        String key = "GLOBZ-EONKS-UXLOY-6EQHS-EWAFF-XTFQ7";
        Map<String,String> params = new HashMap<>();
        params.put("from",from);
        params.put("to",to);
        params.put("policy","NAV_POINT_FIRST");
//        params.put("poi_options","address_format=short;radius=500;page_size=20;page_index=3");
        Map<String, Object> resultMap = ReverseAddressResolutionUtil.analysisDynamicParam(key,url,params);
    }
}
