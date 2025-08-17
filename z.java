import java.util.*;

public class z{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        ArrayList<Author> Auth= new ArrayList<>();
        for(int i =0;i<3;i++){
            int a=Integer.parseInt(sc.nextLine());
            String b= sc.nextLine();
            String c=sc.nextLine();
            int d= Integer.parseInt(sc.nextLine());
            ArrayList<Book> Books=new ArrayList<Book>();
            for(int j =0 ;j<d;j++){
                int e=Integer.parseInt(sc.nextLine());
                String f= sc.nextLine();
                int g = Integer.parseInt(sc.nextLine());
                Book bo=new Book (e,f,g);
                Books.add(bo);
            }
            Author au= new Author(a,b,c,Books);
            Auth.add(au);
        }

        int authId=Integer.parseInt(sc.nextLine());
        String nation =sc.nextLine();
        getUniqueYears(Auth,authId);
        getBooks(Auth,nation);
        sc.close();

    }


    public static void getUniqueYears(ArrayList<Author> auth,int authId){
        ArrayList<Book> ans= new ArrayList<>();
        boolean flag1=false;
        for(Author a:auth){
            if(a.getId()==authId){
                flag1=true;
                for (Book b:a.books){
                    ans.add(b);
                }
            }
        }
        if(!flag1){System.out.println("No such Author found");return ;}

        if(ans.isEmpty()){
            System.out.println("No books found for Author");
            return;
        }
        Collections.sort(ans,new Comparator<Book>(){
            @Override
            public int compare(Book b1,Book b2){
                return b2.getYear()-b1.getYear();
            }
        });

        HashSet<Book> ans1=new HashSet<>();
        for(Book i:ans){
           ans1.add(i);
        }

        for(Book b:ans1){
            System.out.println(b.getYear());
        }

        return;
    }

    public static void getBooks(ArrayList<Author> Auth,String nation){
        ArrayList<Book> ans=new ArrayList<>();
        for(Author a:Auth){
            if(a.getNationality().equalsIgnoreCase(nation)){
                for(Book b:a.getBooks()){
                    ans.add(b);
                }
            }
        }
        if(ans.isEmpty()){
            System.out.println("No Books Found");
            return ;
        }

        Collections.sort(ans,new Comparator<Book>(){
            @Override
            public int compare(Book b1,Book b2){
                return b2.getYear()-b1.getYear();
            }
        });
        for(Book s:ans){
            System.out.println(s.getTitle()+"#"+s.getYear());
        }
        return ;
    }


}

class Book{
    int id;
    String title;
    int year;

    Book(int id,String title,int year){
        this.id=id;
        this.title=title;
        this.year=year;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
}

class Author{
    int id;
    String name;
    String nationality;
    ArrayList<Book> books;

    Author(int id,String name,String nationality,ArrayList<Book> books){
        this.id=id;
        this.name=name;
        this.nationality=nationality;
        this.books=books;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getNationality() {
        return nationality;
    }
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }
    public ArrayList<Book> getBooks() {
        return books;
    }
    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }
}
