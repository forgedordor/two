package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class afqj extends fcyz implements fdat {
    Object a;
    int b;
    /* synthetic */ Object c;
    final /* synthetic */ fdjx d;
    final /* synthetic */ afqm e;
    final /* synthetic */ fhaz f;
    final /* synthetic */ vvw g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afqj(fdjx fdjxVar, afqm afqmVar, fhaz fhazVar, vvw vvwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = fdjxVar;
        this.e = afqmVar;
        this.f = fhazVar;
        this.g = vvwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((afqj) c((fcvv) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        if (r1.c(r2, r7, r3, r6) == r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Conversation conversation;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            Conversation conversation2 = (Conversation) ((fcvv) this.c).b;
            afqm afqmVar = this.e;
            vvw vvwVar = this.g;
            this.c = conversation2;
            this.a = afqmVar;
            this.b = 1;
            Object objA = afqmVar.n.a(vvwVar, this);
            if (objA != fcylVar) {
                conversation = conversation2;
                obj = objA;
                obj2 = afqmVar;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj3 = this.a;
        conversation = (Conversation) this.c;
        fctl.b(obj);
        obj2 = obj3;
        vvw vvwVar2 = (vvw) obj;
        if (vvwVar2 == null) {
            eksp ekspVar = afqm.a;
            afqm afqmVar2 = (afqm) obj2;
            cujd cujdVar = afqmVar2.s;
            String string = afqmVar2.e.getString(R.string.failed_to_send_messages);
            string.getClass();
            cujdVar.a(string);
            return fctx.a;
        }
        afqm afqmVar3 = this.e;
        fhaz fhazVar = this.f;
        fhazVar.getClass();
        this.c = null;
        this.a = null;
        this.b = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        afqj afqjVar = new afqj(this.d, this.e, this.f, this.g, fcxyVar);
        afqjVar.c = obj;
        return afqjVar;
    }
}
