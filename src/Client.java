
/**
 *
 * @author Zachary Adolphsen
 * @version March 22, 2024
 *
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Client {

    /**
     * @param args the command line arguments
     * @throws java.io.FileNotFoundException
     */
    public static void main(String[] args) throws FileNotFoundException{

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a absolute path and file name: ");
        String path = scan.nextLine();

        File file = new File(path);

        while (!(file.exists())) {
            System.out.println("INVALID. Try Again");
            path = scan.nextLine();
            file = new File(path);
        }

        Scanner fileScanner = new Scanner(file);

        while (fileScanner.hasNextLine()) {
            try {
                String expression = fileScanner.nextLine();
                System.out.println("\n\nExpression: " + expression);

                LinkedQueue<String> infix = new LinkedQueue<>();

                String[] tokens = expression.split(" ");

                for (String token : tokens) {
                    infix.enqueue(token);
                }

                LinkedQueue<String> postfix = ShuntingYard.toPostFix(infix);
                LinkedQueue<String> copy1 = copyQueue(postfix);
                LinkedQueue<String> copy2 = copyQueue(postfix);

                //System.out.println("");

                System.out.print("Postfix Expression: ");
                while (!postfix.isEmpty()) {
                    System.out.print(postfix.dequeue() + " ");
                }
                System.out.println("");

                System.out.print("Evaluation: " + ShuntingYard.evaluatePostFix(copy1));

                LinkedBinaryTree<String> tree = ShuntingYard.toTree(copy2);

                System.out.print("\nPre-Order: ");
                for (Position<String> p : tree.preorder()) {
                    System.out.print(p.getElement() + " ");
                }

                System.out.print("\ninOrder: ");
                for (Position<String> p : tree.inorder()) {
                    System.out.print(p.getElement() + " ");
                }

                System.out.print("\nPost-Order: ");
                for (Position<String> p : tree.postorder()) {
                    System.out.print(p.getElement() + " ");
                }

                System.out.print("\nEuler Tour Binary: ");
                eulerTourBinary(tree, tree.root());
                System.out.print("\n");

            } catch (IllegalArgumentException iae) {
                System.out.print("INVALID EXPRESSION\n");
            } 

        }
        
        fileScanner.close();

        scan.close();

    }
    
    /**
     * 
     * @param original
     * @return 
     */
    private static LinkedQueue<String> copyQueue(LinkedQueue<String> original) {

        LinkedQueue<String> copy = new LinkedQueue<>();

        for (int i = 0; i < original.size(); i++) {
            String temp = original.dequeue();
            copy.enqueue(temp);
            original.enqueue(temp);
        }

        return copy;
    }
    
    
    /**
     * 
     * @param t
     * @param p 
     */
    public static void eulerTourBinary(LinkedBinaryTree<String> t, Position<String> p) {
        //previsit
        if (!(t.isRoot(p)) && t.isInternal(p)) {
            System.out.print("(");
        }
        if (t.left(p) != null) {
            eulerTourBinary(t, t.left(p));
        }

        // in-visit
        System.out.print(p.getElement() + " ");

        if (t.right(p) != null) {
            eulerTourBinary(t, t.right(p));
        }

        //post-visit
        if (!(t.isRoot(p)) && t.isInternal(p)) {
            System.out.print(")");
        }

    }

}


// C:\Users\zlado\OneDrive - North Dakota University System\Spring 2024\Lab108_TestCases.txt