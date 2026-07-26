public class Targets {

    String[] options = { 
"Quacky",
"Banana",
"Candle",
"Dancer",
"Baboon",
"Badger",
"Garden",
"Hammer",
"Island",
"Jacket",
"Kettle",
"Ladder",
"Market",
"Nestle",
"Dahlia",
"Pencil",
"Quince",
"Easing",
"Sunset",
"Tumble",
"Echoes",
"Vessel",
"Window",
"Fading",
"Yellow",
"Gagaku" } ; 

        private String target ; 

        public Targets()
        {
            int randomNum = (int)(Math.random() * 26); // 0 to 25 
            target = options[randomNum] ; 
        }
        public String getTarget() 
        {
            return target ; 
        }

}
