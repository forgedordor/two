package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cwfn extends fcyz implements fdat {
    int a;
    final /* synthetic */ cwfo b;
    final /* synthetic */ ResolvedRecipient c;
    final /* synthetic */ chpq d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwfn(cwfo cwfoVar, ResolvedRecipient resolvedRecipient, chpq chpqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cwfoVar;
        this.c = resolvedRecipient;
        this.d = chpqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cwfn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (defpackage.fdxs.c(r7, r6) == r0) goto L21;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            cwfo cwfoVar = this.b;
            cwfoVar.m.a();
            ((ains) cwfoVar.l.c.h.b()).e("Bugle.PhotoSelector.Save.Selection.Count", this.d != chpq.PROFILE_PEOPLE_SHARING_SOURCE ? 1 : 2);
            return fctx.a;
        }
        cwfo cwfoVar2 = this.b;
        eiju eijuVarF = cwfoVar2.f.F(cwfoVar2.d, this.c.F(), this.d.ordinal() != 1 ? chpm.PREFER_PROFILE_PHOTO : chpm.PREFER_CONTACT_PHOTO);
        eijuVarF.getClass();
        this.a = 1;
        if (fdxs.c(eijuVarF, this) != fcylVar) {
        }
        return fcylVar;
        eiju eijuVarV = this.b.g.v(this.c);
        eijuVarV.getClass();
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cwfn(this.b, this.c, this.d, fcxyVar);
    }
}
