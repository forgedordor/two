package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zvm extends fcyz implements fdat {
    int a;
    final /* synthetic */ ckmc b;
    final /* synthetic */ ajmh c;
    final /* synthetic */ MessageId d;
    final /* synthetic */ anhj e;
    final /* synthetic */ ckmn f;
    final /* synthetic */ fhaz g;
    final /* synthetic */ zvn h;
    final /* synthetic */ angn i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zvm(ckmc ckmcVar, ajmh ajmhVar, MessageId messageId, anhj anhjVar, ckmn ckmnVar, fhaz fhazVar, angn angnVar, zvn zvnVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ckmcVar;
        this.c = ajmhVar;
        this.d = messageId;
        this.e = anhjVar;
        this.f = ckmnVar;
        this.g = fhazVar;
        this.i = angnVar;
        this.h = zvnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((zvm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        if (r12 != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        if (defpackage.ajmi.a(r4, r5, r6, r7, r8, r9) == r0) goto L25;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        zvm zvmVar;
        dnwx dnwxVar;
        dnwy dnwyVar;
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
                fhazVar.getClass();
                angn angnVar = this.i;
                this.a = 1;
                Object objB = ajmi.b(ajmhVar, messageId, anhjVar, ckmnVar, fhazVar, angnVar, this);
                zvmVar = this;
            } else {
                zvmVar = this;
                ajmh ajmhVar2 = zvmVar.c;
                ajmhVar2.getClass();
                MessageId messageId2 = zvmVar.d;
                anhj anhjVar2 = zvmVar.e;
                ckmn ckmnVar2 = zvmVar.f;
                fhaz fhazVar2 = zvmVar.g;
                fhazVar2.getClass();
                zvmVar.a = 2;
            }
            return fcylVar;
        }
        zvmVar = this;
        if (i == 1) {
            if ((zvmVar.e instanceof angp) && (dnwxVar = zvmVar.h.b) != null) {
                ckmn ckmnVar3 = zvmVar.f;
                int iOrdinal = ckmnVar3.ordinal();
                if (iOrdinal == 1) {
                    dnwyVar = dnwy.a;
                } else {
                    if (iOrdinal != 2) {
                        Objects.toString(ckmnVar3);
                        throw new IllegalArgumentException("Reaction surface not supported as emotify entry point: ".concat(ckmnVar3.toString()));
                    }
                    dnwyVar = dnwy.b;
                }
                dnwxVar.b(dnwyVar);
            }
        }
        zvmVar.h.a.c(zvmVar.b, zvmVar.f, zvmVar.d);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new zvm(this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.h, fcxyVar);
    }
}
