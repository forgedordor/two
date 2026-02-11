package defpackage;

import java.util.List;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzxl {
    private static final ejxk d = ejxk.b('/').a();
    public static final dzxk a = new dzxh();
    public static final dzxk b = new dzxi();
    public static final dzxk c = new dzxj();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List a(String str) {
        return ekjz.g(d.i(str), new ejvr() { // from class: dzxg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return erxf.a((String) obj);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(dzxk dzxkVar, evug evugVar) {
        String strA = dzxkVar.a(evugVar);
        String strB = dzxkVar.b(evugVar);
        if (!strA.isEmpty() || strB.isEmpty()) {
            dzxkVar.c(evugVar, null);
        } else {
            dzxkVar.c(evugVar, erxf.a(strB));
        }
        dzxkVar.d(evugVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01d2, code lost:
    
        if (java.util.regex.Pattern.matches(".*unmatched serializable field(s) declared", r0) == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00da, code lost:
    
        if (r0.equals("Attempt to do a synchronize operation on a null object") == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0102, code lost:
    
        if (java.util.regex.Pattern.matches("Conflicting default method implementations .+", r0) == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0134, code lost:
    
        if (java.util.regex.Pattern.matches("Method '.+' implementing interface method '.+' is not public", r0) == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0158, code lost:
    
        if (r1 != false) goto L123;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final eoih c(eoih eoihVar) {
        boolean zStartsWith;
        String str = eoihVar.d;
        if (!str.isEmpty()) {
            switch (eoihVar.c) {
                case "java.io.InvalidClassException":
                    if (!Pattern.matches("cannot bind .+ descriptor to .+", str)) {
                        if (!Pattern.matches("Circular reference\\.", str)) {
                            if (!Pattern.matches(".*class invalid for deserialization", str)) {
                                if (!Pattern.matches("Class descriptor should be initialized", str)) {
                                    if (!Pattern.matches(".*enum descriptor has non-zero .+", str)) {
                                        if (!Pattern.matches(".*enum type", str)) {
                                            if (!Pattern.matches(".*incompatible types for field .+", str)) {
                                                if (!Pattern.matches(".*invalid descriptor for field .+", str)) {
                                                    if (!Pattern.matches(".*local class incompatible: .+", str)) {
                                                        if (!Pattern.matches(".*local class name incompatible with stream class .+", str)) {
                                                            if (!Pattern.matches("multiple serializable fields named .+", str)) {
                                                                if (!Pattern.matches(".*no valid constructor", str)) {
                                                                    if (!Pattern.matches(".*serializable and externalizable flags conflict", str)) {
                                                                        if (!Pattern.matches(".*Serializable incompatible with Externalizable", str)) {
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                case "java.lang.AbstractMethodError":
                    zStartsWith = str.startsWith("abstract method ");
                    break;
                case "java.lang.ArithmeticException":
                    zStartsWith = str.equals("divide by zero");
                    break;
                case "java.lang.ArrayIndexOutOfBoundsException":
                    zStartsWith = Pattern.matches("length=\\d+; index=-?\\d+", str);
                    break;
                case "java.lang.ArrayStoreException":
                    zStartsWith = Pattern.matches(".+ cannot be stored in an array of type .+", str);
                    break;
                case "java.lang.ClassCastException":
                    zStartsWith = Pattern.matches(".+ cannot be cast to .+", str);
                    break;
                case "java.lang.IllegalAccessError":
                    if (!Pattern.matches("Illegal class access: '.+' attempting to access .+'", str)) {
                        if (!Pattern.matches("Illegal class access ('.+' attempting to access '.+') in attempt to invoke .+ method .+", str)) {
                            if (!Pattern.matches("Method '.+' is inaccessible to class '.+'", str)) {
                                if (!Pattern.matches("Field '.+' is inaccessible to class '.+'", str)) {
                                    if (!Pattern.matches("Final field '.+' cannot be written to by method '.+'", str)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    break;
                case "java.lang.IncompatibleClassChangeError":
                    if (!Pattern.matches("The method '.+' was expected to be of type .+ but instead was found to be of type .+", str)) {
                        if (!Pattern.matches("Class '.+' does not implement interface '.+' in call to '.+'", str)) {
                            if (!Pattern.matches("Expected '.+' to be a (?:static|instance) field rather than a (?:static|instance) field", str)) {
                                break;
                            }
                        }
                    }
                    break;
                case "java.lang.IndexOutOfBoundsException":
                    zStartsWith = Pattern.matches("length=\\d+; index=-?\\d+", str);
                    break;
                case "java.lang.NullPointerException":
                    if (!Pattern.matches("Attempt to (?:read from|write to) field '.+' on a null object reference in method '.+'", str)) {
                        if (!Pattern.matches("Attempt to invoke .+ method '.+' on a null object reference", str)) {
                            if (!str.equals("Attempt to read from null array")) {
                                if (!str.equals("Attempt to write to null array")) {
                                    if (!str.equals("Attempt to get length of null array")) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    break;
                case "java.lang.StringIndexOutOfBoundsException":
                    zStartsWith = Pattern.matches("length=\\d+; index=\\d+", str);
                    break;
                case "java.lang.WrongMethodTypeException":
                    zStartsWith = Pattern.matches("Expected .+ but was .+", str);
                    break;
                default:
                    eoie eoieVar = (eoie) eoihVar.toBuilder();
                    long jLongValue = erxf.a(str).longValue();
                    eoieVar.copyOnWrite();
                    eoih eoihVar2 = (eoih) eoieVar.instance;
                    eoihVar2.b = 4 | eoihVar2.b;
                    eoihVar2.e = jLongValue;
                    eoieVar.copyOnWrite();
                    eoih eoihVar3 = (eoih) eoieVar.instance;
                    eoihVar3.b &= -3;
                    eoihVar3.d = eoih.a.d;
                    return (eoih) eoieVar.build();
            }
        }
        return eoihVar;
    }
}
