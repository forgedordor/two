package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nrl extends nrg {
    public final String a;
    public final ekgb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public nrl(String str, String str2, List list) {
        super(str);
        mee.a(!list.isEmpty());
        this.a = str2;
        ekgb ekgbVarN = ekgb.n(list);
        this.b = ekgbVarN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static List d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v60, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r0v69, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r0v74, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r0v80, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r0v86, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r1v40, resolved type: E */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0113  */
    @Override // defpackage.nrg, defpackage.mbs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(mbq mbqVar) throws NumberFormatException {
        char c;
        String str = this.f;
        switch (str.hashCode()) {
            case 82815:
                if (!str.equals("TAL")) {
                    c = 65535;
                    break;
                } else {
                    c = 6;
                    break;
                }
            case 82878:
                if (str.equals("TCM")) {
                    c = 16;
                    break;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c = '\f';
                    break;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = 2;
                    break;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = 4;
                    break;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c = 18;
                    break;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = '\b';
                    break;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = 0;
                    break;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c = 20;
                    break;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = '\n';
                    break;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = 7;
                    break;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c = 17;
                    break;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c = 22;
                    break;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c = '\r';
                    break;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c = 14;
                    break;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c = 15;
                    break;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c = 21;
                    break;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 1;
                    break;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = 3;
                    break;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = 5;
                    break;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c = 19;
                    break;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = '\t';
                    break;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 11;
                    break;
                }
                break;
        }
        try {
            switch (c) {
                case 0:
                case 1:
                    mbqVar.a = (CharSequence) this.b.get(0);
                    break;
                case 2:
                case 3:
                    mbqVar.b = (CharSequence) this.b.get(0);
                    break;
                case 4:
                case 5:
                    mbqVar.d = (CharSequence) this.b.get(0);
                    break;
                case 6:
                case 7:
                    mbqVar.c = (CharSequence) this.b.get(0);
                    break;
                case '\b':
                case '\t':
                    String[] strArrAh = mgb.ah((String) this.b.get(0), "/");
                    int i = Integer.parseInt(strArrAh[0]);
                    Integer numValueOf = strArrAh.length > 1 ? Integer.valueOf(Integer.parseInt(strArrAh[1])) : null;
                    mbqVar.h = Integer.valueOf(i);
                    mbqVar.i = numValueOf;
                    break;
                case '\n':
                case 11:
                    mbqVar.l = Integer.valueOf(Integer.parseInt((String) this.b.get(0)));
                    break;
                case '\f':
                case '\r':
                    String str2 = (String) this.b.get(0);
                    int i2 = Integer.parseInt(str2.substring(2, 4));
                    int i3 = Integer.parseInt(str2.substring(0, 2));
                    mbqVar.m = Integer.valueOf(i2);
                    mbqVar.n = Integer.valueOf(i3);
                    break;
                case 14:
                    List listD = d((String) this.b.get(0));
                    int size = listD.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                mbqVar.n = (Integer) listD.get(2);
                            }
                        }
                        mbqVar.m = (Integer) listD.get(1);
                    }
                    mbqVar.l = (Integer) listD.get(0);
                    break;
                case 15:
                    List listD2 = d((String) this.b.get(0));
                    int size2 = listD2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                mbqVar.q = (Integer) listD2.get(2);
                            }
                        }
                        mbqVar.p = (Integer) listD2.get(1);
                    }
                    mbqVar.o = (Integer) listD2.get(0);
                    break;
                case 16:
                case 17:
                    mbqVar.s = (CharSequence) this.b.get(0);
                    break;
                case 18:
                case 19:
                    mbqVar.t = (CharSequence) this.b.get(0);
                    break;
                case 20:
                case 21:
                    mbqVar.r = (CharSequence) this.b.get(0);
                    break;
                case 22:
                    ekgb ekgbVar = this.b;
                    Integer numG = eonc.g((String) ekgbVar.get(0));
                    if (numG != null) {
                        String strA = nrh.a(numG.intValue());
                        if (strA != null) {
                            mbqVar.w = strA;
                            break;
                        }
                    } else {
                        mbqVar.w = (CharSequence) ekgbVar.get(0);
                        break;
                    }
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            nrl nrlVar = (nrl) obj;
            if (Objects.equals(this.f, nrlVar.f) && Objects.equals(this.a, nrlVar.a) && ekjz.h(this.b, nrlVar.b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.f.hashCode() + 527;
        String str = this.a;
        return (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nrg
    public final String toString() {
        return this.f + ": description=" + this.a + ": values=" + String.valueOf(this.b);
    }
}
