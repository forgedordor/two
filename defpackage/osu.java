package defpackage;

import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class osu {
    public final Object a;
    public final ouv b;
    public final oph c;
    public final oph d;
    public final fdpl e = owq.a(new osq(this, null));
    private final fdap f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public osu(fdap fdapVar, Object obj, ouv ouvVar) {
        this.f = fdapVar;
        this.a = obj;
        this.b = ouvVar;
        byte[] bArr = null;
        this.c = new oph(bArr);
        this.d = new oph(bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: owd */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(owd owdVar, fcxy fcxyVar) throws Throwable {
        osr osrVar;
        Object obj;
        if (fcxyVar instanceof osr) {
            osrVar = (osr) fcxyVar;
            int i = osrVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                osrVar.d = i - Integer.MIN_VALUE;
            } else {
                osrVar = new osr(this, fcxyVar);
            }
        }
        Object objInvoke = osrVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = osrVar.d;
        if (i2 == 0) {
            fctl.b(objInvoke);
            fdap fdapVar = this.f;
            osrVar.a = owdVar;
            osrVar.d = 1;
            objInvoke = fdapVar.invoke(osrVar);
            obj = owdVar;
            if (objInvoke == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = osrVar.a;
            fctl.b(objInvoke);
            obj = obj2;
        }
        owd owdVar2 = (owd) objInvoke;
        if (owdVar2 instanceof opd) {
            ((opd) owdVar2).a(this.b.a);
        }
        if (owdVar2 == obj) {
            throw new IllegalStateException("An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource.");
        }
        owdVar2.f(new oss(this));
        if (obj != null) {
            ((owd) obj).g(new ost(this));
        }
        if (obj != null) {
            ((owd) obj).e();
        }
        if (ovs.a(3)) {
            Objects.toString(owdVar2);
            ovs.b(3, "Generated new PagingSource ".concat(String.valueOf(owdVar2)));
        }
        return owdVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.c.a(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        this.c.a(true);
    }
}
