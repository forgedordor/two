package defpackage;

import j$.util.Optional;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class uzt extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ uzu d;
    final /* synthetic */ String e;
    final /* synthetic */ epiv f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uzt(uzu uzuVar, String str, epiv epivVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = uzuVar;
        this.e = str;
        this.f = epivVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((uzt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:7:0x0011 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:5:0x000d, B:24:0x0057, B:32:0x0070, B:34:0x007a, B:35:0x007b, B:38:0x007e, B:39:0x0080, B:42:0x0083, B:43:0x0089), top: B:46:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:5:0x000d, B:24:0x0057, B:32:0x0070, B:34:0x007a, B:35:0x007b, B:38:0x007e, B:39:0x0080, B:42:0x0083, B:43:0x0089), top: B:46:0x0007 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4, types: [dzub, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        agrr agrrVarA;
        dzub dzubVar;
        Object obj3 = fcyl.a;
        ?? D = this.c;
        try {
            if (D != 0) {
                obj2 = this.b;
                ?? r1 = this.a;
                try {
                    fctl.b(obj);
                    dzubVar = r1;
                } catch (ejde e) {
                    e = e;
                    dzua dzuaVar = dzua.ERROR;
                    throw agre.a(e);
                } catch (CancellationException e2) {
                    e = e2;
                    dzua dzuaVar2 = dzua.CANCEL;
                    throw e;
                } catch (Exception e3) {
                    e = e3;
                    dzua dzuaVar3 = dzua.ERROR;
                    fbrb fbrbVar = agrd.a;
                    agrrVarA = agrd.a(e);
                    if (agrrVarA == null) {
                        throw agrrVarA;
                    }
                    throw e;
                }
            } else {
                fctl.b(obj);
                uzu uzuVar = this.d;
                D = uzuVar.a.d();
                dzua dzuaVar4 = dzua.SUCCESS;
                try {
                    String str = this.e;
                    epiv epivVar = this.f;
                    boolean z = false;
                    if (((Boolean) crbf.ba.e()).booleanValue() && ((Optional) uzuVar.b.b()).isPresent()) {
                        z = true;
                    }
                    this.a = D;
                    this.b = dzuaVar4;
                    this.c = 1;
                    obj = uzuVar.d(str, epivVar, z, this);
                    if (obj == obj3) {
                        return obj3;
                    }
                    obj2 = dzuaVar4;
                    dzubVar = D;
                } catch (ejde e4) {
                    e = e4;
                    dzua dzuaVar5 = dzua.ERROR;
                    throw agre.a(e);
                } catch (CancellationException e5) {
                    e = e5;
                    dzua dzuaVar22 = dzua.CANCEL;
                    throw e;
                } catch (Exception e6) {
                    e = e6;
                    dzua dzuaVar32 = dzua.ERROR;
                    fbrb fbrbVar2 = agrd.a;
                    agrrVarA = agrd.a(e);
                    if (agrrVarA == null) {
                    }
                } catch (Throwable th) {
                    th = th;
                    obj3 = dzuaVar4;
                    this.d.a.f((dzub) D, new dzfh("MagicRewriteRequestToServer"), null, (dzua) obj3);
                    throw th;
                }
            }
            epis episVar = (epis) obj;
            this.d.a.f(dzubVar, new dzfh("MagicRewriteRequestToServer"), null, (dzua) obj2);
            return episVar;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new uzt(this.d, this.e, this.f, fcxyVar);
    }
}
