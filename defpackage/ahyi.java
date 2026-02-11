package defpackage;

import java.io.File;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahyi extends fcyz implements fdap {
    int a;
    final /* synthetic */ ahzi b;
    final /* synthetic */ UUID c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahyi(ahzi ahziVar, UUID uuid, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = ahziVar;
        this.c = uuid;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c2, code lost:
    
        if (r5.s(r1, r2, r4) == r0) goto L29;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        switch (i) {
            case 0:
                ahzi ahziVar = this.b;
                if (ahziVar.m.a()) {
                    cobl coblVar = (cobl) ahziVar.n.b();
                    this.a = 1;
                    if (coblVar.f(this) != fcylVar) {
                    }
                    return fcylVar;
                }
            case 1:
                ahwd ahwdVar = (ahwd) this.b.b.b();
                UUID uuid = this.c;
                this.a = 2;
                obj = ahwdVar.o(uuid, this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            case 2:
                obj.getClass();
                if (((ahto) obj).c == aiaf.CREATED) {
                    ahzi ahziVar2 = this.b;
                    UUID uuid2 = this.c;
                    this.a = 3;
                    String[] strArr = bmkn.a;
                    bmkd bmkdVar = new bmkd();
                    bmkdVar.f("clearBackupIdMap");
                    bmkdVar.e();
                    bmkdVar.d();
                    Object objS = ((ahwd) ahziVar2.b.b()).s(uuid2, aiaf.DATABASE_RESTORING, this);
                    if (objS != fcylVar) {
                        objS = fctx.a;
                    }
                    if (objS != fcylVar) {
                    }
                    return fcylVar;
                }
            case 3:
                ahzi ahziVar3 = this.b;
                UUID uuid3 = this.c;
                this.a = 4;
                obj = ahziVar3.k(uuid3, this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            case 4:
                ahzi ahziVar4 = this.b;
                azvv azvvVar = ((ahzk) ahziVar4.k).a;
                File file = (File) obj;
                if (azvvVar.c) {
                    UUID uuid4 = this.c;
                    this.a = 5;
                    if (ahziVar4.p(file, uuid4, this) != fcylVar) {
                    }
                    return fcylVar;
                }
                ayso aysoVar = (ayso) ahziVar4.e.b();
                this.a = 6;
                if (aysoVar.a(file, azvvVar, this) != fcylVar) {
                }
                return fcylVar;
            case 5:
            case 6:
                ahwd ahwdVar2 = (ahwd) this.b.b.b();
                UUID uuid5 = this.c;
                aiaf aiafVar = aiaf.DATABASE_RESTORE_COMPLETE;
                this.a = 7;
                break;
            default:
                return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new ahyi(this.b, this.c, (fcxy) obj).b(fctx.a);
    }
}
