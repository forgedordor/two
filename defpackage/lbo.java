package defpackage;

import android.text.SpannableStringBuilder;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lbo {
    static final lbq a;
    static final lbo b;
    static final lbo c;
    public static final /* synthetic */ int d = 0;
    private static final String e;
    private static final String f;
    private final boolean g;
    private final int h;
    private final lbq i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        lbq lbqVar = lbu.c;
        a = lbqVar;
        e = Character.toString((char) 8206);
        f = Character.toString((char) 8207);
        b = new lbo(false, 2, lbqVar);
        c = new lbo(true, 2, lbqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lbo(boolean z, int i, lbq lbqVar) {
        this.g = z;
        this.h = i;
        this.i = lbqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static lbo a() {
        return new lbm().a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r1 != 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        if (r2 != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        if (r0.c <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        switch(r0.a()) {
            case 14: goto L62;
            case 15: goto L62;
            case 16: goto L61;
            case 17: goto L61;
            case 18: goto L60;
            default: goto L67;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        if (r1 != r3) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007c, code lost:
    
        if (r1 != r3) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007e, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007f, code lost:
    
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0082, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0083, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int d(CharSequence charSequence) {
        byte b2;
        lbn lbnVar = new lbn(charSequence);
        lbnVar.c = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = lbnVar.c;
            if (i4 < lbnVar.b && i == 0) {
                CharSequence charSequence2 = lbnVar.a;
                char cCharAt = charSequence2.charAt(i4);
                lbnVar.d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, lbnVar.c);
                    lbnVar.c += Character.charCount(iCodePointAt);
                    b2 = Character.getDirectionality(iCodePointAt);
                } else {
                    lbnVar.c++;
                    b2 = lbn.b(lbnVar.d);
                }
                if (b2 != 0) {
                    if (b2 == 1 || b2 == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (b2 != 9) {
                        switch (b2) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int e(CharSequence charSequence) {
        lbn lbnVar = new lbn(charSequence);
        lbnVar.c = lbnVar.b;
        int i = 0;
        while (true) {
            int i2 = i;
            while (lbnVar.c > 0) {
                byte bA = lbnVar.a();
                if (bA != 0) {
                    if (bA == 1 || bA == 2) {
                        if (i == 0) {
                            return 1;
                        }
                        if (i2 == 0) {
                            break;
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i2 == i) {
                                    return -1;
                                }
                                i--;
                                break;
                            case 16:
                            case 17:
                                if (i2 == i) {
                                    return 1;
                                }
                                i--;
                                break;
                            case 18:
                                i++;
                                break;
                            default:
                                if (i2 != 0) {
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i == 0) {
                        return -1;
                    }
                    if (i2 == 0) {
                        break;
                    }
                }
            }
            return 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String b(String str) {
        return c(str, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c(String str, lbq lbqVar) {
        String str2;
        if (str == null) {
            return null;
        }
        boolean zA = lbqVar.a(str, str.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z = false;
        String str3 = "";
        if ((this.h & 2) != 0) {
            boolean zA2 = (zA ? lbu.b : lbu.a).a(str, str.length());
            boolean z2 = this.g;
            if (z2) {
                str2 = (z2 || (zA2 && d(str) != -1)) ? "" : f;
                spannableStringBuilder.append((CharSequence) str2);
            } else if (zA2 || d(str) == 1) {
                str2 = e;
                spannableStringBuilder.append((CharSequence) str2);
            } else {
                zA2 = false;
                if (z2) {
                    spannableStringBuilder.append((CharSequence) str2);
                }
            }
        }
        boolean z3 = this.g;
        if (zA != z3) {
            spannableStringBuilder.append(true != zA ? (char) 8234 : (char) 8235);
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append((CharSequence) str);
        }
        boolean zA3 = (zA ? lbu.b : lbu.a).a(str, str.length());
        if (!z3) {
            if (zA3 || e(str) == 1) {
                str3 = e;
            }
            spannableStringBuilder.append((CharSequence) str3);
            return spannableStringBuilder.toString();
        }
        z = zA3;
        if (z3 && (!z || e(str) == -1)) {
            str3 = f;
        }
        spannableStringBuilder.append((CharSequence) str3);
        return spannableStringBuilder.toString();
    }
}
