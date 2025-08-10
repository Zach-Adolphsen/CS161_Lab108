/**
 *
 * @author Zachary Adolphsen
 * @version March 22, 2024
 * 
 * 
 */


public class ShuntingYard {
    
    /**
     * 
     * @param infix
     * @return 
     */
    public static LinkedQueue<String> toPostFix(LinkedQueue<String> infix){
        LinkedQueue<String> postfix = new LinkedQueue<>();
        LinkedStack<String> opStack = new LinkedStack<>();
        
        while(!infix.isEmpty()){
            String current = infix.dequeue();
            
            switch(current){
                case "(":
                case "[":
                case "{":
                    opStack.push(current);
                    break;
                case "+":
                case "-":
                    while(!opStack.isEmpty() && !isOpenSymbol(opStack.top()))
                        postfix.enqueue(opStack.pop());
                    opStack.push(current);
                    break;
                case "*":
                case "/":
                    while( !opStack.isEmpty() && ( opStack.top().equals("*") || opStack.top().equals("/") ) )
                        postfix.enqueue(opStack.pop());
                    opStack.push(current);
                    break;
                case ")":
                case "}":
                case "]":
                    while( !opStack.isEmpty() && !isOpenSymbol(opStack.top()) )
                        postfix.enqueue(opStack.pop());
                    if (opStack.isEmpty() || !isMatch(opStack.top(), current) ) // no match
                        throw new IllegalArgumentException();
                    opStack.pop();
                    break;
                default:
                    postfix.enqueue(current);
            }  
        }
        
        while(!opStack.isEmpty()){
            if(isOpenSymbol(opStack.top()))
                throw new IllegalArgumentException();
            postfix.enqueue(opStack.pop());
        }
        
        return postfix;
    }
    
    /**
     * 
     * @param s
     * @return 
     */
    private static boolean isOpenSymbol(String s){
        return s.equals("(") || s.equals("[") || s.equals("{");
    }
    
    /**
     * 
     * @param left
     * @param right
     * @return 
     */
    private static boolean isMatch(String left, String right){
        switch(left){
            case "(":
                return right.equals(")");
            case "[":
                return right.equals("]");
            case "{":
                return right.equals("}");
            default:
                return false;
        }
    }
    // -------- Now you have post-fix expression --------
    
    
    // -------- EVALUATING EXPRESSION --------
    /**
     * 
     * @param postfix
     * @return 
     */
    public static String evaluatePostFix(LinkedQueue<String> postfix){
        
        LinkedStack<String> opStack = new LinkedStack<>();
        
        while(!postfix.isEmpty()){
            String current = postfix.dequeue();
            
            switch(current){
                
                case "+":
                    if(opStack.size() < 2){
                        throw new IllegalArgumentException("Invalid Expression");
                    }
                    double addop2 = Double.parseDouble(opStack.pop());
                    double addop1 =  Double.parseDouble(opStack.pop());
                    double addvalue = addop1 + addop2;
                    opStack.push(Double.toString(addvalue));
                    break;
                case "-":
                    if(opStack.size() < 2){
                        throw new IllegalArgumentException("Invalid Expression");
                    }
                    double subop2 = Double.parseDouble(opStack.pop());
                    double subop1 = Double.parseDouble(opStack.pop());
                    double subvalue = subop1 - subop2;
                    opStack.push(Double.toString(subvalue));
                    break;
                case "*":
                    if(opStack.size() < 2){
                        throw new IllegalArgumentException("Invalid Expression");
                    }
                    double multop2 = Double.parseDouble(opStack.pop());
                    double multop1 = Double.parseDouble(opStack.pop());
                    double multvalue = multop1 * multop2;
                    opStack.push(Double.toString(multvalue));
                    break;
                case "/":
                    if(opStack.size() < 2){
                        throw new IllegalArgumentException("Invalid Expression");
                    }
                    double divop2 = Double.parseDouble(opStack.pop());
                    double divop1 = Double.parseDouble(opStack.pop());
                    double divvalue = divop1 * divop2;
                    opStack.push(Double.toString(divvalue));
                    break;
                default:
                    opStack.push(current);
                    break;
            }
            
        }
        
        if (opStack.size() != 1){
            throw new IllegalArgumentException("Invalid Expression");
        }
        
        return opStack.top();
    }
    // -------- End of EvaluatePostFix method --------
    
    /**
     * 
     * @param s
     * @return 
     */
    private static boolean isOperator(String s){
        return s.equals("+")
                || s.equals("-")
                || s.equals("*")
                || s.equals("/");
    }
        
    // -------- Start of toBinaryTree method --------
    /**
     * 
     * @param postfix
     * @return 
     */
    public static LinkedBinaryTree<String> toTree(LinkedQueue<String> postfix){
        
        LinkedStack<LinkedBinaryTree<String>> opStack = new LinkedStack<>();
        
        while(!postfix.isEmpty()){
            String token = postfix.dequeue();
            
            if(!isOperator(token)){
                
                LinkedBinaryTree<String> operandTree = new LinkedBinaryTree<>();
                operandTree.addRoot(token);
                opStack.push(operandTree);
                
            } else{
                LinkedBinaryTree<String> operatorTree = new LinkedBinaryTree<>();
                operatorTree.addRoot(token);
                
                LinkedBinaryTree<String> rightTree = opStack.pop();
                LinkedBinaryTree<String> leftTree = opStack.pop();
                operatorTree.attach(operatorTree.root(), leftTree, rightTree);
                
                opStack.push(operatorTree);
            }     
            
        }
        
        if(opStack.size() != 1){
            throw new IllegalArgumentException("Invalid Expression");
        }
        
        return opStack.pop();
          
    }
    
    
    
}
