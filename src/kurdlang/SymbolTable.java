package kurdlang;
import java.util.HashSet;
import java.util.Set;
public class SymbolTable {
private Set<String> variables = new HashSet<>();
public boolean declare(String var) {
return variables.add(var); // false if already declared
}
public boolean isDeclared(String var) {
return variables.contains(var);
}
}