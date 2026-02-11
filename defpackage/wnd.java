package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wnd implements wms {
    public final cqmt a;
    private final fcyh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wnd(cqmt cqmtVar, fcyh fcyhVar) {
        fcyhVar.getClass();
        this.a = cqmtVar;
        this.b = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wms
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(vvr vvrVar, wmv wmvVar, String str, fcxy fcxyVar) throws Throwable {
        wnb wnbVar;
        dlto dltoVar;
        Object obj;
        String strA;
        String str2;
        Object obj2;
        dlto dltoVar2;
        if (fcxyVar instanceof wnb) {
            wnbVar = (wnb) fcxyVar;
            int i = wnbVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                wnbVar.e = i - Integer.MIN_VALUE;
            } else {
                wnbVar = new wnb(this, fcxyVar);
            }
        }
        Object obj3 = wnbVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = wnbVar.e;
        if (i2 == 0) {
            fctl.b(obj3);
            dltd dltdVar = vvrVar.a;
            if (!(dltdVar instanceof dlto)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            dltoVar = (dlto) dltdVar;
            doig doigVar = dltoVar.a;
            String str3 = dltoVar.b;
            obj = vvrVar.b.c;
            strA = doigVar.a();
            Object obj4 = Uri.parse(str3);
            if (obj == null) {
                obj = obj4;
            }
            str2 = dltoVar.d;
            if (str2 != null) {
                obj2 = obj4;
                String str4 = strA;
                obj.getClass();
                str2.getClass();
                return new wno(new wns(str4, (Uri) obj, str2, dltoVar.c, vvrVar.b.b), (Uri) obj2);
            }
            fcyh fcyhVarA = eicg.a(this.b);
            wnc wncVar = new wnc(null, this, strA);
            wnbVar.f = vvrVar;
            wnbVar.g = dltoVar;
            wnbVar.h = strA;
            wnbVar.a = obj4;
            wnbVar.b = obj;
            wnbVar.e = 1;
            Object objA = fdin.a(fcyhVarA, wncVar, wnbVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            dltoVar2 = dltoVar;
            obj2 = obj4;
            obj3 = objA;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj5 = wnbVar.b;
            obj2 = wnbVar.a;
            strA = wnbVar.h;
            dltoVar2 = wnbVar.g;
            vvr vvrVar2 = wnbVar.f;
            fctl.b(obj3);
            obj = obj5;
            vvrVar = vvrVar2;
        }
        str2 = (String) obj3;
        dltoVar = dltoVar2;
        String str42 = strA;
        obj.getClass();
        str2.getClass();
        return new wno(new wns(str42, (Uri) obj, str2, dltoVar.c, vvrVar.b.b), (Uri) obj2);
    }
}
