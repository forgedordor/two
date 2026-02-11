package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aibo extends fcyz implements fdat {
    int a;
    final /* synthetic */ aice b;
    final /* synthetic */ UUID c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aibo(aice aiceVar, UUID uuid, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = aiceVar;
        this.c = uuid;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aibo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c3, code lost:
    
        if (r10.b(r1, r2, r9) == r0) goto L41;
     */
    /* JADX WARN: Path cross not found for [B:32:0x008e, B:38:0x00c6], limit reached: 40 */
    /* JADX WARN: Path cross not found for [B:38:0x00c6, B:32:0x008e], limit reached: 40 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00e7 -> B:12:0x0035). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        Instant instant;
        long jG;
        aiaf aiafVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdjxVar = (fdjx) this.d;
        } else {
            if (i == 1) {
                fdjxVar = (fdjx) this.d;
                fctl.b(obj);
                ahto ahtoVar = (ahto) obj;
                aiafVar = ahtoVar == null ? ahtoVar.c : null;
                aiafVar.getClass();
                if (ahuj.a(aiafVar)) {
                    if (fdjy.g(fdjxVar)) {
                        aice aiceVar = this.b;
                        UUID uuid = this.c;
                        this.d = fdjxVar;
                        this.a = 2;
                        obj = aiceVar.d.o(uuid, this);
                        if (obj != fcylVar) {
                            ahto ahtoVar2 = (ahto) obj;
                            if (ahtoVar2 == null) {
                            }
                            instant.getClass();
                            if (!fdbq.f(instant, Instant.EPOCH)) {
                            }
                            long j = fdhi.a;
                            Object objB = this.b.h.b();
                            objB.getClass();
                            jG = fdhk.g(((Number) objB).longValue(), fdhl.d);
                            this.d = fdjxVar;
                            this.a = 3;
                            if (fdkj.d(jG, this) != fcylVar) {
                            }
                        }
                        return fcylVar;
                    }
                    this.b.j.h("Stalled execution job for session [%s] has been cancelled", this.c);
                }
                return fctx.a;
            }
            if (i == 2) {
                fdjxVar = (fdjx) this.d;
                fctl.b(obj);
                ahto ahtoVar22 = (ahto) obj;
                instant = ahtoVar22 == null ? ahtoVar22.i : null;
                instant.getClass();
                if (!fdbq.f(instant, Instant.EPOCH)) {
                    aice aiceVar2 = this.b;
                    Duration durationBetween = Duration.between(instant, aiceVar2.e.f());
                    Object objB2 = aiceVar2.g.b();
                    objB2.getClass();
                    if (durationBetween.compareTo(Duration.ofMinutes(((Number) objB2).longValue())) >= 0) {
                        ahwe ahweVar = aiceVar2.c;
                        UUID uuid2 = this.c;
                        aiaf aiafVar2 = aiaf.STALLED;
                        this.d = null;
                        this.a = 4;
                    }
                    return fcylVar;
                }
                long j2 = fdhi.a;
                Object objB3 = this.b.h.b();
                objB3.getClass();
                jG = fdhk.g(((Number) objB3).longValue(), fdhl.d);
                this.d = fdjxVar;
                this.a = 3;
                if (fdkj.d(jG, this) != fcylVar) {
                }
                return fcylVar;
            }
            if (i != 3) {
                fctl.b(obj);
                return fctx.a;
            }
            fdjxVar = (fdjx) this.d;
            fctl.b(obj);
        }
        this.d = fdjxVar;
        this.a = 1;
        obj = this.b.d.o(this.c, this);
        if (obj != fcylVar) {
            ahto ahtoVar3 = (ahto) obj;
            if (ahtoVar3 == null) {
            }
            aiafVar.getClass();
            if (ahuj.a(aiafVar)) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aibo aiboVar = new aibo(this.b, this.c, fcxyVar);
        aiboVar.d = obj;
        return aiboVar;
    }
}
