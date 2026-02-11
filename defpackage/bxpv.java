package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import j$.time.Duration;
import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bxpv extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ feav f;
    final /* synthetic */ bxqa g;
    final /* synthetic */ MessageId h;
    final /* synthetic */ coik i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxpv(feav feavVar, bxqa bxqaVar, MessageId messageId, coik coikVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = feavVar;
        this.g = bxqaVar;
        this.h = messageId;
        this.i = coikVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bxpv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0058 A[Catch: all -> 0x0068, TRY_LEAVE, TryCatch #0 {all -> 0x0068, blocks: (B:12:0x0047, B:14:0x0058), top: B:21:0x0047 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        Object obj4;
        feav feavVar;
        ConcurrentHashMap concurrentHashMap;
        fcyl fcylVar = fcyl.a;
        int i = this.e;
        if (i == 0) {
            fctl.b(obj);
            long millis = bxqa.a.toMillis();
            this.e = 1;
            if (fdkj.c(millis, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            obj4 = this.d;
            obj3 = this.c;
            obj2 = this.b;
            Object obj5 = this.a;
            fctl.b(obj);
            feavVar = obj5;
            try {
                Duration duration = bxqa.a;
                concurrentHashMap = ((bxqa) obj2).c;
                if (fdbq.f(concurrentHashMap.get(obj3), obj4)) {
                    concurrentHashMap.remove(obj3);
                    ((bxqa) obj2).d.remove(obj3);
                }
                feavVar.d();
                return fctx.a;
            } catch (Throwable th) {
                feavVar.d();
                throw th;
            }
        }
        fctl.b(obj);
        feav feavVar2 = this.f;
        feavVar2.getClass();
        obj2 = this.g;
        obj3 = this.h;
        coik coikVar = this.i;
        this.a = feavVar2;
        this.b = obj2;
        this.c = obj3;
        this.d = coikVar;
        this.e = 2;
        if (feavVar2.b(this) != fcylVar) {
            obj4 = coikVar;
            feavVar = feavVar2;
            Duration duration2 = bxqa.a;
            concurrentHashMap = ((bxqa) obj2).c;
            if (fdbq.f(concurrentHashMap.get(obj3), obj4)) {
            }
            feavVar.d();
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bxpv(this.f, this.g, this.h, this.i, fcxyVar);
    }
}
