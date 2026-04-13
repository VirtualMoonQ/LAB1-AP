public class StrictPolicy implements ClassificationPolicy {
    @Override
    public Classification classify(Student s){
        if(s.failedCount() >= 1) {return Classification.FAIL;}
        else{
            if(s.getGpa4() >= 3.7 && s.failedCount() == 0) {return Classification.EXCELLENT;}
            else if(s.getGpa4() >= 3.3) {return Classification.GOOD;}
            else if(s.getGpa4() >= 2.7) {return Classification.FAIR;}
            else if(s.getGpa4() >= 2.2) {return Classification.PASS;}
            else {return Classification.FAIL;}
        }
    }
}
