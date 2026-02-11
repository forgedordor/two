package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class yzy extends fcyz implements fdat {
    int a;
    final /* synthetic */ ckmc b;
    final /* synthetic */ ajmh c;
    final /* synthetic */ MessageId d;
    final /* synthetic */ anhj e;
    final /* synthetic */ ckmn f;
    final /* synthetic */ fhaz g;
    final /* synthetic */ zaa h;
    final /* synthetic */ angn i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yzy(ckmc ckmcVar, ajmh ajmhVar, MessageId messageId, anhj anhjVar, ckmn ckmnVar, fhaz fhazVar, angn angnVar, zaa zaaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ckmcVar;
        this.c = ajmhVar;
        this.d = messageId;
        this.e = anhjVar;
        this.f = ckmnVar;
        this.g = fhazVar;
        this.i = angnVar;
        this.h = zaaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((yzy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if (r11 != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
    
        if (defpackage.ajmi.a(r1, r2, r3, r4, r5, r6) == r0) goto L18;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        yzy yzyVar;
        dnwx dnwxVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            if (this.b == ckmc.REMOVE_REACTION) {
                ajmh ajmhVar = this.c;
                ajmhVar.getClass();
                MessageId messageId = this.d;
                anhj anhjVar = this.e;
                ckmn ckmnVar = this.f;
                fhaz fhazVar = this.g;
                angn angnVar = this.i;
                this.a = 1;
                Object objB = ajmi.b(ajmhVar, messageId, anhjVar, ckmnVar, fhazVar, angnVar, this);
                yzyVar = this;
            } else {
                yzyVar = this;
                ajmh ajmhVar2 = yzyVar.c;
                ajmhVar2.getClass();
                MessageId messageId2 = yzyVar.d;
                anhj anhjVar2 = yzyVar.e;
                ckmn ckmnVar2 = yzyVar.f;
                fhaz fhazVar2 = yzyVar.g;
                yzyVar.a = 2;
            }
            return fcylVar;
        }
        yzyVar = this;
        if (i == 1) {
            if ((yzyVar.e instanceof angp) && (dnwxVar = yzyVar.h.o) != null) {
                dnwxVar.b(dnwy.a);
            }
        }
        yzyVar.h.g.c(yzyVar.b, yzyVar.f, yzyVar.d);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new yzy(this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.h, fcxyVar);
    }
}
