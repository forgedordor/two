package defpackage;

import j$.util.Optional;
import java.util.EnumSet;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bzbw extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final /* synthetic */ bzbx g;
    final /* synthetic */ bzbz h;
    final /* synthetic */ String i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzbw(bzbx bzbxVar, bzbz bzbzVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = bzbxVar;
        this.h = bzbzVar;
        this.i = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bzbw) c((ainv) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v22, resolved type: java.lang.Object */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00fa, code lost:
    
        if (r12.d(r11) == null) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e5 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0012, B:60:0x0154, B:12:0x002a, B:57:0x013e, B:15:0x0040, B:37:0x00d6, B:38:0x00e2, B:39:0x00e5, B:61:0x015a, B:62:0x015d, B:40:0x00e9, B:41:0x00ee, B:42:0x00ef, B:54:0x0121, B:45:0x00f6, B:47:0x00fc, B:52:0x0114, B:53:0x0120, B:18:0x0055, B:23:0x0072, B:25:0x0081, B:33:0x00b2, B:26:0x008b, B:28:0x0092, B:29:0x009c, B:31:0x00a4, B:32:0x00ae, B:21:0x0064), top: B:72:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e9 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0012, B:60:0x0154, B:12:0x002a, B:57:0x013e, B:15:0x0040, B:37:0x00d6, B:38:0x00e2, B:39:0x00e5, B:61:0x015a, B:62:0x015d, B:40:0x00e9, B:41:0x00ee, B:42:0x00ef, B:54:0x0121, B:45:0x00f6, B:47:0x00fc, B:52:0x0114, B:53:0x0120, B:18:0x0055, B:23:0x0072, B:25:0x0081, B:33:0x00b2, B:26:0x008b, B:28:0x0092, B:29:0x009c, B:31:0x00a4, B:32:0x00ae, B:21:0x0064), top: B:72:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ef A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0012, B:60:0x0154, B:12:0x002a, B:57:0x013e, B:15:0x0040, B:37:0x00d6, B:38:0x00e2, B:39:0x00e5, B:61:0x015a, B:62:0x015d, B:40:0x00e9, B:41:0x00ee, B:42:0x00ef, B:54:0x0121, B:45:0x00f6, B:47:0x00fc, B:52:0x0114, B:53:0x0120, B:18:0x0055, B:23:0x0072, B:25:0x0081, B:33:0x00b2, B:26:0x008b, B:28:0x0092, B:29:0x009c, B:31:0x00a4, B:32:0x00ae, B:21:0x0064), top: B:72:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0012, B:60:0x0154, B:12:0x002a, B:57:0x013e, B:15:0x0040, B:37:0x00d6, B:38:0x00e2, B:39:0x00e5, B:61:0x015a, B:62:0x015d, B:40:0x00e9, B:41:0x00ee, B:42:0x00ef, B:54:0x0121, B:45:0x00f6, B:47:0x00fc, B:52:0x0114, B:53:0x0120, B:18:0x0055, B:23:0x0072, B:25:0x0081, B:33:0x00b2, B:26:0x008b, B:28:0x0092, B:29:0x009c, B:31:0x00a4, B:32:0x00ae, B:21:0x0064), top: B:72:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fc A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0012, B:60:0x0154, B:12:0x002a, B:57:0x013e, B:15:0x0040, B:37:0x00d6, B:38:0x00e2, B:39:0x00e5, B:61:0x015a, B:62:0x015d, B:40:0x00e9, B:41:0x00ee, B:42:0x00ef, B:54:0x0121, B:45:0x00f6, B:47:0x00fc, B:52:0x0114, B:53:0x0120, B:18:0x0055, B:23:0x0072, B:25:0x0081, B:33:0x00b2, B:26:0x008b, B:28:0x0092, B:29:0x009c, B:31:0x00a4, B:32:0x00ae, B:21:0x0064), top: B:72:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a4  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        Object objB;
        Throwable thC;
        bzbx bzbxVar;
        Object obj2;
        String str;
        Object objK;
        EnumSet enumSetA;
        Object objA2;
        bzbx bzbxVar2;
        String str2;
        Object obj3;
        Object obj4;
        cpyi cpyiVarA;
        Object objB2;
        bzbx bzbxVar3;
        Object obj5;
        Object objC;
        fcyl fcylVar = fcyl.a;
        int i = this.f;
        try {
        } catch (Throwable th) {
            objA = fctl.a(th);
        }
        if (i == 0) {
            fctl.b(obj);
            bzbxVar = this.g;
            obj2 = this.h;
            str = this.i;
            this.a = obj2;
            this.b = str;
            this.c = bzbxVar;
            this.f = 1;
            objK = bzbxVar.k(this);
            if (objK != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            bzbxVar = (bzbx) this.c;
            str = (String) this.b;
            obj2 = this.a;
            fctl.b(obj);
            objK = obj;
        } else {
            if (i != 2) {
                if (i != 3) {
                    fctl.b(obj);
                    objC = ((fctk) obj).a;
                    fctl.b(objC);
                    objA = (bzcd) objC;
                    fctk fctkVar = new fctk(objA);
                    bzbx bzbxVar4 = this.g;
                    bzbz bzbzVar = this.h;
                    Object obj6 = fctkVar.a;
                    bzbzVar.getClass();
                    bzhe bzheVar = bzbxVar4.i;
                    objB = bzheVar.b(obj6, avbk.CMS_EVENT_TYPE_UPDATE_TRIGGERED, bzbzVar, Optional.empty());
                    bzheVar.g(objB, bzhh.a);
                    bzheVar.e(objB, bzbzVar);
                    bzheVar.d(objB, bzbzVar);
                    if (fctk.d(objB)) {
                        ((eksl) bzhe.a.h()).D("Updated %s row %s from CMS", bzheVar.e, ((bzcd) objB).a);
                    }
                    thC = fctk.c(objB);
                    if (thC != null) {
                        ((eksl) ((eksl) bzhe.a.j()).g(thC)).t("Could not update %s row", bzheVar.e);
                    }
                    return fctkVar;
                }
                EnumSet enumSet = (EnumSet) this.c;
                bzbxVar3 = (bzbx) this.b;
                obj5 = this.a;
                fctl.b(obj);
                enumSetA = enumSet;
                objB2 = obj;
                bzce bzceVar = bzbxVar3.f;
                this.a = null;
                this.b = null;
                this.c = null;
                this.f = 4;
                objC = bzceVar.c(objB2, (bzbz) obj5, enumSetA, this);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                fctl.b(objC);
                objA = (bzcd) objC;
                fctk fctkVar2 = new fctk(objA);
                bzbx bzbxVar42 = this.g;
                bzbz bzbzVar2 = this.h;
                Object obj62 = fctkVar2.a;
                bzbzVar2.getClass();
                bzhe bzheVar2 = bzbxVar42.i;
                objB = bzheVar2.b(obj62, avbk.CMS_EVENT_TYPE_UPDATE_TRIGGERED, bzbzVar2, Optional.empty());
                bzheVar2.g(objB, bzhh.a);
                bzheVar2.e(objB, bzbzVar2);
                bzheVar2.d(objB, bzbzVar2);
                if (fctk.d(objB)) {
                }
                thC = fctk.c(objB);
                if (thC != null) {
                }
                return fctkVar2;
            }
            Object obj7 = this.e;
            obj3 = this.d;
            bzbxVar2 = (bzbx) this.c;
            String str3 = (String) this.b;
            Object obj8 = this.a;
            fctl.b(obj);
            enumSetA = obj7;
            str2 = str3;
            obj4 = obj8;
            objA2 = obj;
            bzbe bzbeVar = bzbxVar2.e;
            cpyiVarA = bzbeVar.a(objA2);
            cpyi cpyiVar = cpyi.UNKNOWN;
            switch (cpyiVarA) {
                case null:
                    break;
                case 1:
                case 4:
                case 5:
                case 8:
                case 9:
                case 12:
                case 13:
                case 16:
                case 18:
                case 19:
                case 20:
                    String str4 = bzbxVar2.d;
                    int i2 = bzbxVar2.g;
                    str2.getClass();
                    throw new cpyx(a.a(str4, "Trying to update a ", " that has not been backed up"), ekgb.r(new cpyp(str2, i2 != 1 ? i2 != 2 ? 1 : 2 : 3)));
                case 2:
                case 3:
                case 6:
                case 7:
                case 10:
                case 11:
                case 14:
                case 15:
                case 17:
                    if (bzbeVar.d(objA2) != null) {
                        this.a = obj4;
                        this.b = bzbxVar2;
                        this.c = enumSetA;
                        this.d = null;
                        this.e = null;
                        this.f = 3;
                        objB2 = bzbeVar.b(objA2, (bnar) obj3, false, enumSetA, this);
                        if (objB2 != fcylVar) {
                            bzbxVar3 = bzbxVar2;
                            obj5 = obj4;
                            bzce bzceVar2 = bzbxVar3.f;
                            this.a = null;
                            this.b = null;
                            this.c = null;
                            this.f = 4;
                            objC = bzceVar2.c(objB2, (bzbz) obj5, enumSetA, this);
                            if (objC == fcylVar) {
                            }
                            fctl.b(objC);
                            objA = (bzcd) objC;
                            fctk fctkVar22 = new fctk(objA);
                            bzbx bzbxVar422 = this.g;
                            bzbz bzbzVar22 = this.h;
                            Object obj622 = fctkVar22.a;
                            bzbzVar22.getClass();
                            bzhe bzheVar22 = bzbxVar422.i;
                            objB = bzheVar22.b(obj622, avbk.CMS_EVENT_TYPE_UPDATE_TRIGGERED, bzbzVar22, Optional.empty());
                            bzheVar22.g(objB, bzhh.a);
                            bzheVar22.e(objB, bzbzVar22);
                            bzheVar22.d(objB, bzbzVar22);
                            if (fctk.d(objB)) {
                            }
                            thC = fctk.c(objB);
                            if (thC != null) {
                            }
                            return fctkVar22;
                        }
                        return fcylVar;
                    }
                    String str42 = bzbxVar2.d;
                    int i22 = bzbxVar2.g;
                    str2.getClass();
                    throw new cpyx(a.a(str42, "Trying to update a ", " that has not been backed up"), ekgb.r(new cpyp(str2, i22 != 1 ? i22 != 2 ? 1 : 2 : 3)));
                case 21:
                    throw new bzdc();
                default:
                    throw new fctg();
            }
        }
        bnar bnarVar = (bnar) objK;
        int i3 = ((bzbz) obj2).b.b;
        if (i3 == bzas.a(3)) {
            enumSetA = EnumSet.of(bzcg.b);
            enumSetA.getClass();
        } else if (i3 == bzas.a(5)) {
            enumSetA = EnumSet.of(bzcg.a);
            enumSetA.getClass();
        } else if (i3 == bzas.a(65)) {
            enumSetA = EnumSet.of(bzcg.c);
            enumSetA.getClass();
        } else {
            enumSetA = bzcf.a();
        }
        fcyh fcyhVarA = eicg.a(bzbxVar.c);
        bzbv bzbvVar = new bzbv(null, bzbxVar, str, enumSetA);
        this.a = obj2;
        this.b = str;
        this.c = bzbxVar;
        this.d = bnarVar;
        this.e = enumSetA;
        this.f = 2;
        objA2 = fdin.a(fcyhVarA, bzbvVar, this);
        if (objA2 == fcylVar) {
            return fcylVar;
        }
        Object obj9 = obj2;
        bzbxVar2 = bzbxVar;
        str2 = str;
        obj3 = bnarVar;
        obj4 = obj9;
        bzbe bzbeVar2 = bzbxVar2.e;
        cpyiVarA = bzbeVar2.a(objA2);
        cpyi cpyiVar2 = cpyi.UNKNOWN;
        switch (cpyiVarA) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bzbw(this.g, this.h, this.i, fcxyVar);
    }
}
