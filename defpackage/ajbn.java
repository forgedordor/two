package defpackage;

import j$.util.Optional;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ajbn extends fcyz implements fdat {
    int a;
    final /* synthetic */ ajbo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajbn(ajbo ajboVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ajboVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ajbn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        efwo efwoVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            efwoVar = (efwo) obj;
            if (efwoVar != null) {
                ajbo ajboVar = this.b;
                if (efwoVar.a() == ajboVar.a.a()) {
                    Iterator it = ((Set) ajboVar.c.b()).iterator();
                    while (it.hasNext()) {
                        ((ajbm) it.next()).a();
                    }
                }
            }
        } else {
            fcsu fcsuVar = this.b.b;
            if (!((Optional) fcsuVar.b()).isEmpty()) {
                ajbu ajbuVar = (ajbu) ((Optional) fcsuVar.b()).get();
                this.a = 1;
                obj = ajbuVar.a(this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                efwoVar = (efwo) obj;
                if (efwoVar != null) {
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ajbn(this.b, fcxyVar);
    }
}
