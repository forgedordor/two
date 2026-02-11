package defpackage;

import j$.util.Map;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xya implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ Map b;
    final /* synthetic */ xxe c;
    final /* synthetic */ int d;
    final /* synthetic */ fdjx e;
    final /* synthetic */ xye f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xya(fdpm fdpmVar, Map map, xxe xxeVar, int i, fdjx fdjxVar, xye xyeVar) {
        this.a = fdpmVar;
        this.b = map;
        this.c = xxeVar;
        this.d = i;
        this.e = fdjxVar;
        this.f = xyeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xxz xxzVar;
        if (fcxyVar instanceof xxz) {
            xxzVar = (xxz) fcxyVar;
            int i = xxzVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xxzVar.b = i - Integer.MIN_VALUE;
            } else {
                xxzVar = new xxz(this, fcxyVar);
            }
        }
        Object obj2 = xxzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xxzVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            yby ybyVar = (yby) obj;
            Map map = this.b;
            xxe xxeVar = this.c;
            int i3 = this.d;
            List list = xxeVar.a;
            String strA = ((ajlt) list.get(i3)).b().a();
            if (strA == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            xxd xxdVar = null;
            xwn xwnVar = (xwn) Map.EL.getOrDefault(map, strA, null);
            if (xwnVar != null) {
                fdjx fdjxVar = this.e;
                ajlt ajltVar = (ajlt) list.get(i3);
                xye xyeVar = this.f;
                xxdVar = new xxd(fdjxVar, ajltVar, xwnVar, ybyVar, xyeVar.j, xyeVar.d, xyeVar.e, new xxc(((eoth) ((arli) xyeVar.h).a.b()).a("bugle.enable_send_button_improvements_in_media_viewer"), xyeVar.g.a(), xyeVar.f.a()));
            }
            xxzVar.b = 1;
            if (fdpmVar.fO(xxdVar, xxzVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
