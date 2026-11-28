package Model;

import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;

/**
 * ObjectInputStream que só permite desserializar classes de pacotes conhecidos
 * (Model, java.util, java.lang, java.time), mitigando a desserializacao de
 * dados nao confiaveis (CWE-502).
 */
public class SafeObjectInputStream extends ObjectInputStream {

    public SafeObjectInputStream(InputStream in) throws IOException {
        super(in);
    }

    @Override
    protected Class<?> resolveClass(ObjectStreamClass desc)
            throws IOException, ClassNotFoundException {
        String nome = desc.getName();
        String base = nome;
        while (base.startsWith("[")) {          // tipos array
            base = base.substring(1);
        }
        if (base.startsWith("L") && base.endsWith(";")) {
            base = base.substring(1, base.length() - 1);
        }
        boolean permitido = base.length() == 1   // primitivos (int, double, ...)
                || base.startsWith("Model.")
                || base.startsWith("java.util.")
                || base.startsWith("java.lang.")
                || base.startsWith("java.time.");
        if (!permitido) {
            throw new InvalidClassException(
                    "Classe nao permitida na desserializacao: " + nome);
        }
        return super.resolveClass(desc);
    }
}
