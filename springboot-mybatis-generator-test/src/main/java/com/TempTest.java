package com;

public class TempTest {

    public static boolean judgeAnswer(String answer,String standardAnswer){

        if(standardAnswer.length()==1)//单选
        {
            if(standardAnswer.equals(answer))
            {
                return true;
            }else{
                return false;
            }
        }
        else if(answer.length()==standardAnswer.length())
        {
            char [] answerArr =answer.toCharArray();
            //判断answerArr中的字符是否全在standardAnswerArr中 如果是就得全分
            int flag = 1 ;//标志，一旦有一个字符不在standardAnswerArr中 就变为 0,不得分
            for(int i=0;i<answerArr.length;i++)
            {
                if(standardAnswer.indexOf(String.valueOf(answerArr[i]))==-1)
                {
                    flag = 0;
                    break;
                }
            }
            if(flag == 1)
            {
                return true;
            } else {
                return false;
            }
        }else{
            return false;
        }
    }

    public static void main(String[] args) {
//        String u = "https://blog.csdn.net/wwq0813/article/details/90256058/znjj/xxqj/xzgx";
//        System.out.println(u.contains("/znjj/sjsj/xzgx"));
        System.out.println(judgeAnswer("ACB","BAC"));

    }
}
