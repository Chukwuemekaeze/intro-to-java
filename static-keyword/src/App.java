public class App {
    public static void main(String[] args) throws Exception {
        Friend friend1 = new Friend("Spongebob");
        Friend friend2 = new Friend("Patrick");
        Friend friend3 = new Friend("Squidward");

        System.out.println(Friend.numOfFriends);
        System.out.println(friend2.numOfFriends);
    }
}
