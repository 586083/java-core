public class DataType {
    public byte aByte;  //1byte // Stores small whole numbers.//-128 to 127
    public char aChar;  //2byte // Stores a single Unicode character // '\u0000' to '\uffff' (0 to 65,535)
    public short aShort; //2byte // Stores moderate-sized whole numbers. //-32,768 to 32,767
    public int anInt;   //4byte //-2,147,483,648 to 2,147,483,647
    public float aFloat;   //4byte //Sufficient for 6 to 7 decimal digits
    public long aLong; //8byte //Used for very large whole numbers. //-9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
    public double aDouble; //The default and most common type for decimal values. //Sufficient for about 15 decimal digits
}
