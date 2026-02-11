package j$.desugar.sun.nio.fs;

import j$.nio.file.FileSystem;
import j$.nio.file.I;
import j$.nio.file.Path;
import j$.nio.file.attribute.F;
import j$.nio.file.z;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes9.dex */
public final class i extends FileSystem {
    public final String a;
    public final String b;
    public final m c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(m mVar, String str, String str2) {
        this.c = mVar;
        this.a = str;
        this.b = str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.nio.file.FileSystem
    public final Set C() {
        return g.O(new Object[]{"basic"});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.nio.file.FileSystem
    public final Iterable g() {
        throw new UnsupportedOperationException("");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.nio.file.FileSystem
    public final Path getPath(String str, String[] strArr) {
        if (strArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            for (String str2 : strArr) {
                if (!str2.isEmpty()) {
                    if (sb.length() > 0) {
                        sb.append('/');
                    }
                    sb.append(str2);
                }
            }
            str = sb.toString();
        }
        return new o(this, str, this.a, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x011e, code lost:
    
        r4 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0134, code lost:
    
        if (r7 != ']') goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0136, code lost:
    
        r1.append("]]");
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0145, code lost:
    
        throw new java.util.regex.PatternSyntaxException("Missing ']", r0, r4 - 1);
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0126  */
    @Override // j$.nio.file.FileSystem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z h(String str) {
        int iIndexOf = str.indexOf(58);
        int i = 0;
        if (iIndexOf <= 0 || iIndexOf == str.length()) {
            throw new IllegalArgumentException(String.format("Requested <syntax>:<pattern> spliterator(':') position(%d) is out of bound in %s", Integer.valueOf(iIndexOf), str));
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring.equalsIgnoreCase("glob")) {
            StringBuilder sb = new StringBuilder("^");
            int i2 = 0;
            boolean z = false;
            while (i2 < strSubstring2.length()) {
                int i3 = i2 + 1;
                char cCharAt = strSubstring2.charAt(i2);
                if (cCharAt != '*') {
                    if (cCharAt != ',') {
                        char c = '/';
                        if (cCharAt == '/') {
                            sb.append(cCharAt);
                        } else if (cCharAt == '?') {
                            sb.append("[^/]");
                        } else if (cCharAt != '{') {
                            if (cCharAt != '}') {
                                if (cCharAt == '[') {
                                    sb.append("[[^/]&&[");
                                    if (g.Y(strSubstring2, i3) == '^') {
                                        sb.append("\\^");
                                        i2 += 2;
                                    } else {
                                        if (g.Y(strSubstring2, i3) == '!') {
                                            sb.append('^');
                                            i3 = i2 + 2;
                                        }
                                        if (g.Y(strSubstring2, i3) == '-') {
                                            sb.append('-');
                                            i2 = i3 + 1;
                                        } else {
                                            i2 = i3;
                                        }
                                    }
                                    boolean z2 = false;
                                    char c2 = 0;
                                    while (true) {
                                        if (i2 >= strSubstring2.length()) {
                                            break;
                                        }
                                        int i4 = i2 + 1;
                                        char cCharAt2 = strSubstring2.charAt(i2);
                                        if (cCharAt2 == ']') {
                                            i2 = i4;
                                            cCharAt = cCharAt2;
                                            break;
                                        }
                                        if (cCharAt2 == c) {
                                            throw new PatternSyntaxException("Explicit 'name separator' in class", strSubstring2, i2);
                                        }
                                        if (cCharAt2 != '\\' && cCharAt2 != '[') {
                                            if (cCharAt2 == '&' && g.Y(strSubstring2, i4) == '&') {
                                            }
                                            sb.append(cCharAt2);
                                            if (cCharAt2 == '-') {
                                                i2 = i4;
                                                cCharAt = cCharAt2;
                                                c2 = cCharAt;
                                                z2 = true;
                                            } else {
                                                if (!z2) {
                                                    throw new PatternSyntaxException("Invalid range", strSubstring2, i2);
                                                }
                                                int i5 = i2 + 2;
                                                cCharAt = g.Y(strSubstring2, i4);
                                                if (cCharAt == 0 || cCharAt == ']') {
                                                    break;
                                                }
                                                if (cCharAt < c2) {
                                                    throw new PatternSyntaxException("Invalid range", strSubstring2, i2 - 1);
                                                }
                                                sb.append(cCharAt);
                                                i2 = i5;
                                                z2 = false;
                                            }
                                            c = '/';
                                        }
                                        sb.append('\\');
                                        sb.append(cCharAt2);
                                        if (cCharAt2 == '-') {
                                        }
                                        c = '/';
                                    }
                                } else if (cCharAt != '\\') {
                                    if (".^$+{[]|()".indexOf(cCharAt) != -1) {
                                        sb.append('\\');
                                    }
                                    sb.append(cCharAt);
                                } else {
                                    if (i3 == strSubstring2.length()) {
                                        throw new PatternSyntaxException("No character to escape", strSubstring2, i2);
                                    }
                                    i2 += 2;
                                    char cCharAt3 = strSubstring2.charAt(i3);
                                    if ("\\*?[{".indexOf(cCharAt3) != -1 || ".^$+{[]|()".indexOf(cCharAt3) != -1) {
                                        sb.append('\\');
                                    }
                                    sb.append(cCharAt3);
                                }
                            } else if (z) {
                                sb.append("))");
                                i2 = i3;
                                z = false;
                            } else {
                                sb.append('}');
                            }
                        } else {
                            if (z) {
                                throw new PatternSyntaxException("Cannot nest groups", strSubstring2, i2);
                            }
                            sb.append("(?:(?:");
                            i2 = i3;
                            z = true;
                        }
                    } else if (z) {
                        sb.append(")|(?:");
                    } else {
                        sb.append(',');
                    }
                    i2 = i3;
                } else if (g.Y(strSubstring2, i3) == '*') {
                    sb.append(".*");
                    i2 += 2;
                } else {
                    sb.append("[^/]*");
                    i2 = i3;
                }
            }
            if (z) {
                throw new PatternSyntaxException("Missing '}", strSubstring2, i2 - 1);
            }
            sb.append('$');
            strSubstring2 = sb.toString();
        } else if (!strSubstring.equalsIgnoreCase("regex")) {
            throw new UnsupportedOperationException("Syntax '" + strSubstring + "' not recognized");
        }
        return new h(i, Pattern.compile(strSubstring2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.nio.file.FileSystem
    public final Iterable i() {
        return g.N(new Object[]{new o(this, "/", this.a, this.b)});
    }

    @Override // j$.nio.file.FileSystem
    public final boolean isOpen() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.nio.file.FileSystem
    public final String l() {
        return "/";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.nio.file.FileSystem
    public final F m() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.nio.file.FileSystem
    public final boolean n() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.nio.file.FileSystem
    public final I p() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.nio.file.FileSystem
    public final j$.nio.file.spi.d t() {
        return this.c;
    }
}
