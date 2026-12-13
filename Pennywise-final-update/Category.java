public class Category{
    private int categoryID;
    private String categoryName;
    private String categoryType;
    
    //cons for category
    public Category(int categoryID, String categoryName, String categoryType){
    this.categoryID = categoryID;
    this.categoryName = categoryName;
    this.categoryType = categoryType;
    }
    //getters for category
    public int getCategoryID(){
    return categoryID;
    }
    public String getCategoryName(){
    return categoryName;
    }
    public String getCategoryType(){
    return categoryType;
    }
    public Category(String categoryName, String categoryType) {
    this.categoryName = categoryName;
    this.categoryType = categoryType;
}
   public String toString() {
    return categoryName;
} 
}