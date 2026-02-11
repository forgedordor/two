package defpackage;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhof implements dhor {
    private final Context a;
    private final Optional b;
    private final dhoi c;
    private final Map d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhof(Context context, Optional optional, dhoi dhoiVar, ahjw ahjwVar) {
        context.getClass();
        dhoiVar.getClass();
        ahjwVar.getClass();
        this.a = context;
        this.b = optional;
        this.c = dhoiVar;
        this.d = new LinkedHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final synchronized dhop c(dhnv dhnvVar) {
        Object objA;
        Map map = this.d;
        objA = map.get(dhnvVar);
        if (objA == null) {
            objA = this.c.a(dhnvVar);
            map.put(dhnvVar, objA);
        }
        return (dhop) objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dhor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fcxy fcxyVar) throws Throwable {
        dhoe dhoeVar;
        dhnv dhnvVar;
        if (fcxyVar instanceof dhoe) {
            dhoeVar = (dhoe) fcxyVar;
            int i = dhoeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhoeVar.c = i - Integer.MIN_VALUE;
            } else {
                dhoeVar = new dhoe(this, fcxyVar);
            }
        }
        Object obj = dhoeVar.a;
        Object obj2 = fcyl.a;
        int i2 = dhoeVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dhop dhopVar = dhoeVar.d;
            fctl.b(obj);
            return dhopVar;
        }
        fctl.b(obj);
        str.getClass();
        fcsu fcsuVar = (fcsu) fdct.b(this.b);
        if (fcsuVar == null || (dhnvVar = (dhnv) fcsuVar.b()) == null) {
            String packageName = this.a.getPackageName();
            packageName.getClass();
            dhnvVar = new dhnv(packageName, str);
        } else {
            if (dhnvVar.a.length() <= 0) {
                dhnvVar = null;
            }
            if (dhnvVar == null) {
            }
        }
        dhop dhopVarC = c(dhnvVar);
        dhoeVar.d = dhopVarC;
        dhoeVar.c = 1;
        Object objA = fdjy.a(new dhon(dhopVarC, null), dhoeVar);
        if (objA != obj2) {
            objA = fctx.a;
        }
        return objA != obj2 ? dhopVarC : obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhor
    public final /* synthetic */ ListenableFuture b() {
        return fdxs.b(fdjy.b(fdkq.b), fcyi.a, fdjz.a, new dhoq(this, null));
    }
}
