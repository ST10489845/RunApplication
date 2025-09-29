
    class CricketRunsScored extends Cricket {
        public CricketRunsScored(String batsman, String stadium, int runsScored) {
            super(batsman, stadium, runsScored);
        }

        public void printReport() {
            System.out.println("BATSMAN RUNS SCORED REPORT");
            System.out.println("CRICKET PLAYER: " + getBatsman());
            System.out.println("STADIUM: " + getStadium());
            System.out.println("TOTAL RUNS SCORED: " + getRunsScored());
        }
    }


