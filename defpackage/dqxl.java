package defpackage;

import android.database.DatabaseUtils;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqxl implements dqxe {
    private final String a;
    private final Object[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqxl(String str, Object[] objArr) {
        this.a = str;
        this.b = objArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v29, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0247 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String c(List list, dqxp dqxpVar) {
        char c;
        int i;
        int i2;
        char c2;
        String string;
        char c3;
        String string2;
        dqwj dqwjVarB;
        final String str;
        String str2;
        dqxl dqxlVar = this;
        String str3 = dqxlVar.a;
        StringBuilder sb = new StringBuilder(str3);
        int length = 0;
        int i3 = 0;
        while (true) {
            int iIndexOf = sb.indexOf("$", length);
            if (iIndexOf == -1) {
                if (i3 >= dqxlVar.b.length - 1) {
                    return sb.toString();
                }
                throw new IllegalArgumentException("too many args for format: ".concat(str3));
            }
            if (iIndexOf == sb.length() - 1) {
                throw new IllegalArgumentException("bad format specifier in format: ".concat(str3));
            }
            int i4 = iIndexOf + 1;
            char cCharAt = sb.charAt(i4);
            if (cCharAt == '$') {
                sb.replace(iIndexOf, iIndexOf + 2, "$");
                length = i4;
            } else {
                Object[] objArr = dqxlVar.b;
                if (i3 >= objArr.length) {
                    throw new IllegalArgumentException("too few args for format: ".concat(str3));
                }
                final Object obj = objArr[i3];
                if (obj == null) {
                    StringBuilder sb2 = new StringBuilder("found null arg at position: ");
                    sb2.append(i3 - 1);
                    throw new IllegalArgumentException(sb2.toString());
                }
                if (cCharAt == 'R') {
                    c = 0;
                    if (obj instanceof dqpo) {
                        throw new IllegalArgumentException(a.g(iIndexOf, "did not expect ColumnReference (use $V rather than $R): at position "));
                    }
                    if (obj instanceof dqxe) {
                        throw new IllegalArgumentException(a.g(iIndexOf, "did not expect SqlExpression (use $V rather than $R): at position "));
                    }
                    if (obj instanceof Number) {
                        throw new IllegalArgumentException(a.g(iIndexOf, "did not expect Number (use $V rather than $R): at position "));
                    }
                } else if (cCharAt != 'V') {
                    c = 0;
                } else {
                    c = 0;
                    if (Collection.EL.stream(ekgb.v(Number.class, String.class, dqpo.class, dqxe.class, List.class)).noneMatch(new Predicate() { // from class: dqxj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        /* renamed from: negate */
                        public final /* synthetic */ Predicate mo538negate() {
                            return Predicate$CC.$default$negate(this);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj2) {
                            return ((Class) obj2).isAssignableFrom(obj.getClass());
                        }
                    })) {
                        throw new IllegalStateException("$V args must be an acceptable class instance -- found ".concat(String.valueOf(obj.getClass().getSimpleName())));
                    }
                    if ((obj instanceof List) && !Collection.EL.stream((List) obj).allMatch(new Predicate() { // from class: dqxk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        /* renamed from: negate */
                        public final /* synthetic */ Predicate mo538negate() {
                            return Predicate$CC.$default$negate(this);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj2) {
                            return obj2 == null || (obj2 instanceof String);
                        }
                    })) {
                        throw new IllegalStateException("List args must be a list of String");
                    }
                }
                int i5 = i3 + 1;
                AtomicInteger atomicInteger = new AtomicInteger(2);
                if (cCharAt == 'R') {
                    i = i5;
                    i2 = i4;
                    c2 = 1;
                    string = obj.toString();
                } else {
                    if (cCharAt != 'V') {
                        throw new IllegalArgumentException("unknown format specifier: " + cCharAt + " at position " + iIndexOf);
                    }
                    if (obj instanceof Number) {
                        string = obj.toString();
                        i = i5;
                        i2 = i4;
                    } else if (obj instanceof String) {
                        string2 = obj.toString();
                        string = DatabaseUtils.sqlEscapeString(string2);
                        i = i5;
                        i2 = i4;
                        c3 = c;
                        if (c3 == 0 || list == null) {
                            String str4 = string;
                            sb.replace(iIndexOf, atomicInteger.get() + iIndexOf, str4);
                            length = iIndexOf + str4.length();
                        } else {
                            sb.replace(iIndexOf, atomicInteger.get() + iIndexOf, "?");
                            if (string2 != null) {
                                string = string2;
                            }
                            list.add(string);
                            length = i2;
                        }
                        dqxlVar = this;
                        i3 = i;
                    } else {
                        boolean z = obj instanceof dqpo;
                        if (z) {
                            int i6 = iIndexOf + 2;
                            if (i6 >= sb.length() || sb.charAt(i6) != '{') {
                                i = i5;
                                i2 = i4;
                                c2 = 1;
                                dqwjVarB = null;
                            } else {
                                StringBuilder sb3 = new StringBuilder();
                                while (true) {
                                    char cCharAt2 = sb.charAt(sb3.length() + iIndexOf + 3);
                                    if (cCharAt2 == '}') {
                                        break;
                                    }
                                    sb3.append(cCharAt2);
                                }
                                String[] strArrSplit = sb3.toString().split(":", -1);
                                dqtm dqtmVar = dqxpVar != null ? dqxpVar.a : null;
                                int length2 = strArrSplit.length;
                                i = i5;
                                if (length2 != 1) {
                                    c2 = 1;
                                    if (length2 != 2) {
                                        throw new IllegalArgumentException("split expected to return 1 or 2 elements ".concat(sb3.toString()));
                                    }
                                    str = strArrSplit[1];
                                    str2 = strArrSplit[c];
                                } else {
                                    c2 = 1;
                                    str = strArrSplit[c];
                                    str2 = "J";
                                }
                                if (str.isEmpty()) {
                                    throw new IllegalArgumentException("empty tag: ".concat(sb3.toString()));
                                }
                                i2 = i4;
                                if (!str2.equals("J") && !str2.equals("X")) {
                                    throw new IllegalArgumentException("invalid tag type: ".concat(String.valueOf(str2)));
                                }
                                if (dqtmVar == null && str2.equals("J")) {
                                    throw new IllegalArgumentException("cannot combine non dynamic join query with J");
                                }
                                dqwjVarB = str2.equals("X") ? new dqwj() { // from class: dqxg
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        String str5 = (String) obj2;
                                        int iIndexOf2 = str5.indexOf(".");
                                        String str6 = str;
                                        if (iIndexOf2 == -1) {
                                            return str6;
                                        }
                                        return String.valueOf(str6).concat(String.valueOf(str5.substring(iIndexOf2)));
                                    }
                                } : dqtmVar != null ? dqtmVar.b(str) : new dqwj() { // from class: dqxh
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        return (String) obj2;
                                    }
                                };
                                atomicInteger.addAndGet(sb3.length() + 2);
                            }
                            if (z) {
                                dqpo dqpoVar = (dqpo) obj;
                                string = dqwjVarB != null ? dqwjVarB.apply(((dqoh) dqpoVar.a).a) : ((dqoh) dqpoVar.a).a;
                            } else {
                                string = "";
                            }
                        } else {
                            i = i5;
                            i2 = i4;
                            c2 = 1;
                            if (obj instanceof dqxe) {
                                string = ((dqxe) obj).ai(dqxpVar);
                            } else if (obj instanceof List) {
                                string = (String) Collection.EL.stream((List) obj).map(new Function() { // from class: dqxi
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        return obj2 == null ? "NULL" : DatabaseUtils.sqlEscapeString((String) obj2);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).collect(Collectors.joining(","));
                            } else {
                                string = "";
                            }
                        }
                        string2 = null;
                        if (c3 == 0) {
                            String str42 = string;
                            sb.replace(iIndexOf, atomicInteger.get() + iIndexOf, str42);
                            length = iIndexOf + str42.length();
                            dqxlVar = this;
                            i3 = i;
                        }
                    }
                    c3 = c;
                    string2 = null;
                    if (c3 == 0) {
                    }
                }
                c3 = c2;
                string2 = null;
                if (c3 == 0) {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxe
    public final String ai(dqxp dqxpVar) {
        return c(null, dqxpVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxe
    public final String aj(dqxp dqxpVar, List list) {
        return c(list, dqxpVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxe
    public final void ak(dqpu dqpuVar) {
        int i = 0;
        int i2 = 0;
        while (true) {
            String str = this.a;
            int iIndexOf = str.indexOf("$", i);
            if (iIndexOf == -1) {
                return;
            }
            if (iIndexOf == str.length() - 1) {
                throw new IllegalArgumentException("bad format specifier in format: ".concat(str));
            }
            i = iIndexOf + 1;
            Object[] objArr = this.b;
            char cCharAt = str.charAt(i);
            if (i2 >= objArr.length) {
                throw new IllegalArgumentException("too few args for format: ".concat(str));
            }
            int i3 = i2 + 1;
            Object obj = objArr[i2];
            if (cCharAt == 'V' && (obj instanceof dqpo)) {
                dqpuVar.b(obj.toString(), null);
            }
            i2 = i3;
        }
    }
}
