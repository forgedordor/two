package defpackage;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Log;
import j$.util.Comparator;
import java.util.Comparator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqty extends dqpv {
    static final Comparator a = Comparator.CC.naturalOrder();
    static final java.util.Comparator b = Comparator.CC.naturalOrder();
    static final java.util.Comparator c = Comparator.CC.naturalOrder();
    static final java.util.Comparator g = Comparator.CC.naturalOrder();
    static final java.util.Comparator h = Comparator.CC.naturalOrder();
    static final java.util.Comparator i = Comparator.CC.naturalOrder();
    private final Number j;
    private final int k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqty(String str, int i2, Number number) {
        super(str);
        this.k = i2;
        this.j = number;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int h(int i2) {
        if (i2 < 0) {
            return 3;
        }
        return i2 == 0 ? 1 : 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyq
    public final void a(dqxp dqxpVar, StringBuilder sb, List list) {
        if (dqxpVar.d) {
            sb.append('(');
            sb.append(f(dqxpVar.a()));
            sb.append(' ');
            sb.append(g(this.k));
            sb.append("?)");
            list.add(this.j.toString());
            return;
        }
        sb.append('(');
        sb.append(f(dqxpVar.a()));
        sb.append(' ');
        sb.append(g(this.k));
        sb.append(" ");
        sb.append(this.j);
        sb.append(")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyq
    public final void b(dqxp dqxpVar, StringBuilder sb) {
        sb.append('(');
        sb.append(f(dqxpVar.a()));
        sb.append(' ');
        sb.append(g(this.k));
        sb.append(' ');
        sb.append(this.j);
        sb.append(')');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:107:0x010f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00ff  */
    @Override // defpackage.dqyq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean c(dqwg dqwgVar, dqyq dqyqVar) {
        long jDoubleValue;
        long jShortValue;
        int iShortValue;
        long jLongValue;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        if (!(dqyqVar instanceof dqty)) {
            return false;
        }
        dqty dqtyVar = (dqty) dqyqVar;
        if (!dqwgVar.a(this.d).equals(dqtyVar.d)) {
            return false;
        }
        Number number = dqtyVar.j;
        Class<?> cls = number.getClass();
        Number number2 = this.j;
        if (cls != number2.getClass()) {
            return false;
        }
        if (number2 instanceof Long) {
            jShortValue = number.longValue();
            jLongValue = number2.longValue();
        } else {
            if (number2 instanceof Integer) {
                jShortValue = number.intValue();
                iShortValue = number2.intValue();
            } else if (number2 instanceof Short) {
                jShortValue = number.shortValue();
                iShortValue = number2.shortValue();
            } else {
                if (number2 instanceof Float) {
                    jDoubleValue = (long) (number.floatValue() - number2.floatValue());
                } else {
                    if (!(number2 instanceof Double)) {
                        throw new IllegalStateException("found unexpected Number: ".concat(String.valueOf(String.valueOf(number2.getClass()))));
                    }
                    jDoubleValue = (long) (number.doubleValue() - number2.doubleValue());
                }
                i2 = this.k - 1;
                if (i2 != 0) {
                    if ((r8 = dqtyVar.k) == 1) {
                    }
                }
                if (i2 != 1) {
                    switch (i2) {
                        case 6:
                            z = false;
                            i3 = dqtyVar.k - 1;
                            if (i3 != 0) {
                                return z ? true : true;
                            }
                            if (i3 != 1) {
                                switch (i3) {
                                    case 7:
                                        if (!z ? jDoubleValue <= 1 : jDoubleValue <= 0) {
                                        }
                                        break;
                                    case 9:
                                        if (!z ? jDoubleValue <= 0 : jDoubleValue < 0) {
                                        }
                                        break;
                                }
                            }
                            return false;
                        case 7:
                            z2 = false;
                            i4 = dqtyVar.k - 1;
                            if (i4 != 0) {
                                if (z2) {
                                }
                            }
                            if (i4 != 1) {
                                switch (i4) {
                                    case 6:
                                        if (!z2 ? jDoubleValue >= -1 : jDoubleValue >= 0) {
                                        }
                                        break;
                                    case 8:
                                        if (!z2 ? jDoubleValue >= 0 : jDoubleValue > 0) {
                                        }
                                        break;
                                }
                            }
                            return false;
                        case 8:
                            z = true;
                            i3 = dqtyVar.k - 1;
                            if (i3 != 0) {
                            }
                            break;
                        case 9:
                            z2 = true;
                            i4 = dqtyVar.k - 1;
                            if (i4 != 0) {
                            }
                            break;
                    }
                } else {
                    int i5 = dqtyVar.k;
                    if (i5 == 1) {
                        if (jDoubleValue == 0) {
                            jDoubleValue = 0;
                        }
                        return false;
                    }
                    if (i5 == 2 && jDoubleValue == 0) {
                        return false;
                    }
                }
            }
            jLongValue = iShortValue;
        }
        jDoubleValue = jShortValue - jLongValue;
        i2 = this.k - 1;
        if (i2 != 0) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    @Override // defpackage.dqyq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean d(String str, ContentValues contentValues) {
        int iH;
        if (TextUtils.equals(str, this.e)) {
            String str2 = this.f;
            Number number = this.j;
            if (number instanceof Byte) {
                iH = contentValues.get(str2) == null ? 4 : h(a.compare(contentValues.getAsByte(str2), Byte.valueOf(number.byteValue())));
            } else if (number instanceof Short) {
                if (contentValues.get(str2) != null) {
                    iH = h(b.compare(contentValues.getAsShort(str2), Short.valueOf(number.shortValue())));
                }
            } else if (number instanceof Integer) {
                Object obj = contentValues.get(str2);
                if (obj != null) {
                    try {
                        iH = h(c.compare(Integer.valueOf(number.intValue()), Integer.valueOf(obj instanceof Boolean ? ((Boolean) obj).booleanValue() ? 1 : 0 : ((Integer) obj).intValue())));
                    } catch (ClassCastException unused) {
                        Log.e("foobar", "ClassCastException retrieving column value for ".concat(String.valueOf(str2)));
                    }
                }
            } else if (number instanceof Long) {
                if (contentValues.get(str2) != null) {
                    iH = h(g.compare(contentValues.getAsLong(str2), Long.valueOf(number.longValue())));
                }
            } else if (number instanceof Float) {
                if (contentValues.get(str2) != null) {
                    iH = h(h.compare(contentValues.getAsFloat(str2), Float.valueOf(number.floatValue())));
                }
            } else if (number instanceof Double) {
                if (contentValues.get(str2) != null) {
                    iH = h(i.compare(contentValues.getAsDouble(str2), Double.valueOf(number.doubleValue())));
                }
            }
            int i2 = this.k;
            if (iH == 4) {
                return true;
            }
            int i3 = i2 - 1;
            if (i3 != 0) {
                if (i3 != 1) {
                    switch (i3) {
                        case 6:
                            if (iH == 3) {
                                return false;
                            }
                            break;
                        case 7:
                            if (iH == 2) {
                                return false;
                            }
                            break;
                        case 8:
                            if (iH == 3 || iH == 1) {
                                return false;
                            }
                            break;
                        case 9:
                            if (iH == 2 || iH == 1) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                } else if (iH != 1) {
                    return false;
                }
            } else if (iH == 1) {
                return false;
            }
            return true;
        }
        return false;
    }
}
