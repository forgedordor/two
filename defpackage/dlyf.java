package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlyf implements fdpm {
    final /* synthetic */ fdcg a;
    final /* synthetic */ fdcg b;
    final /* synthetic */ long c;
    final /* synthetic */ dlyj d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlyf(fdcg fdcgVar, fdcg fdcgVar2, long j, dlyj dlyjVar) {
        this.a = fdcgVar;
        this.b = fdcgVar2;
        this.c = j;
        this.d = dlyjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ae, code lost:
    
        if (r2.c.fO(r4, r0) != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cd, code lost:
    
        if (r14.c.fO(r2, r0) == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00cf, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0 A[EDGE_INSN: B:34:0x00d0->B:32:0x00d0 BREAK  A[LOOP:0: B:19:0x005e->B:37:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00ae -> B:26:0x00b1). Please report as a decompilation issue!!! */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(dlyp dlypVar, fcxy fcxyVar) throws Throwable {
        dlye dlyeVar;
        Object obj;
        Object obj2;
        ShortBuffer shortBuffer;
        fdcg fdcgVar;
        fdcg fdcgVar2;
        if (fcxyVar instanceof dlye) {
            dlyeVar = (dlye) fcxyVar;
            int i = dlyeVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlyeVar.e = i - Integer.MIN_VALUE;
            } else {
                dlyeVar = new dlye(this, fcxyVar);
            }
        }
        Object obj3 = dlyeVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dlyeVar.e;
        if (i2 == 0) {
            fctl.b(obj3);
            if (dlypVar instanceof dlyo) {
                ShortBuffer shortBufferAsShortBuffer = ((ByteBuffer) ((dlyo) dlypVar).b).order(ByteOrder.nativeOrder()).asShortBuffer();
                shortBufferAsShortBuffer.getClass();
                obj = dlypVar;
                obj2 = shortBufferAsShortBuffer;
                do {
                    shortBuffer = (ShortBuffer) obj2;
                    if (shortBuffer.hasRemaining()) {
                    }
                } while (fdcgVar.a < this.c);
                fdcgVar.a = 0;
                dlyj dlyjVar = this.d;
                dlyo dlyoVar = new dlyo(((dlyo) obj).a, new dqcd(dqcc.a(fdcgVar2.a)));
                dlyeVar.a = obj;
                dlyeVar.b = obj2;
                dlyeVar.e = 1;
            } else if (dlypVar instanceof dlyn) {
                dlyj dlyjVar2 = this.d;
                dlyn dlynVar = new dlyn(((dlyn) dlypVar).a);
                dlyeVar.e = 2;
            }
        } else if (i2 == 1) {
            obj2 = dlyeVar.b;
            Object obj4 = dlyeVar.a;
            fctl.b(obj3);
            obj = obj4;
            this.b.a = 0;
            do {
                shortBuffer = (ShortBuffer) obj2;
                if (shortBuffer.hasRemaining()) {
                    break;
                }
                int iAbs = Math.abs((int) shortBuffer.get());
                fdcgVar = this.a;
                fdcgVar.a++;
                fdcgVar2 = this.b;
                fdcgVar2.a = Math.max(iAbs, fdcgVar2.a);
            } while (fdcgVar.a < this.c);
            fdcgVar.a = 0;
            dlyj dlyjVar3 = this.d;
            dlyo dlyoVar2 = new dlyo(((dlyo) obj).a, new dqcd(dqcc.a(fdcgVar2.a)));
            dlyeVar.a = obj;
            dlyeVar.b = obj2;
            dlyeVar.e = 1;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj3);
        }
        return fctx.a;
    }
}
