package Adarsh.com.Sets_and_Maps.Contact_Challenge;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        List<Contact> emails = ContactData.getData("email");
        List<Contact> phones = ContactData.getData("phone");
        printData("Phone List", phones);
        printData("Email List", emails);

        Set<Contact> emailContacts = new HashSet<>(emails);
        Set<Contact> phoneContacts = new HashSet<>(phones);
        printData("Phone Contacts", phoneContacts);
        printData("Email Contacts", emailContacts);

        int index = emails.indexOf(new Contact("Robin Hood"));
        Contact robinHood = emails.get(index);
        robinHood.addEmail("Sherwood Forest");
        robinHood.addEmail("Sherwood Forest");
        robinHood.replaceEmailIfExists("RHood@sherwoodforest.com",
                "RHood@sherwoodforest.org");
        System.out.println(robinHood);

        Set<Contact> unionAB = new HashSet<>();
        unionAB.addAll(emailContacts);
        unionAB.addAll(phoneContacts);
        printData("( A U B ) union of emails (A) with phones (B) ", unionAB);

        Set<Contact> intersectAB = new HashSet<>(emailContacts);
        intersectAB.retainAll(phoneContacts);
        printData("( A ∩ B ) Intersect of emails (A) with phones (B) ", intersectAB);

        Set<Contact> intersectBA = new HashSet<>(emailContacts);
        intersectBA.retainAll(phoneContacts);
        printData("( A ∩ B ) Intersect of emails (A) with phones (B) ", intersectBA);

        Set<Contact> AminusB = new HashSet<>(emailContacts);
        AminusB.retainAll(emailContacts);
        printData("( A - B ) Set Difference of emails (A) with phones (B) ", AminusB);

        Set<Contact> BminusA = new HashSet<>(emailContacts);
        BminusA.retainAll(emailContacts);
        printData("( B - A ) Set Differece of emails (A) with phones (B) ", BminusA);

        Set<Contact> SymmetricDiff = new HashSet<>(AminusB);
        SymmetricDiff.addAll(BminusA);
        printData("Symmetric Difference: phones and emails ", SymmetricDiff);

        Set<Contact> SymmetricDiff2 = new HashSet<>(unionAB);
        SymmetricDiff2.addAll(intersectAB);
        printData("Symmetric Difference: phones and emails ", SymmetricDiff2);


    }

    public static void printData(String header, Collection<Contact> contacts){

        System.out.println("=".repeat(43));
        System.out.println(header);
        System.out.println("=".repeat(43));
        contacts.forEach(System.out::println);
    }
}
