public class StandardPolicy implements ClassificationPolicy{
    @Override
    public Classification classify(Student s){
        if(s.failedCount() >= 2) {return Classification.FAIL;}
        else{
            if(s.getGpa4() >= 3.6 && s.failedCount() == 0) {return Classification.EXCELLENT;}
            else if(s.getGpa4() >= 3.2) {return Classification.GOOD;}
            else if(s.getGpa4() >= 2.5) {return Classification.FAIR;}
            else if(s.getGpa4() >= 2.0) {return Classification.PASS;}
            else {return Classification.FAIL;}
        }
    }
}
