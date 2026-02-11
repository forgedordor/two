package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxkd implements dxjt {
    private final dxkf a;
    private final dxke b;
    private final dxjt c;
    private final dxtx d;
    private final Context e;
    private final fdjx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxkd(dxkf dxkfVar, dxke dxkeVar, dxjt dxjtVar, dxtx dxtxVar, Context context, fdjx fdjxVar) {
        dxjtVar.getClass();
        dxtxVar.getClass();
        context.getClass();
        fdjxVar.getClass();
        this.a = dxkfVar;
        this.b = dxkeVar;
        this.c = dxjtVar;
        this.d = dxtxVar;
        this.e = context;
        this.f = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxjt
    public final ListenableFuture a(dxjx dxjxVar) {
        dxjxVar.getClass();
        return fdxs.b(this.f, fcyi.a, fdjz.a, new dxkb(this, dxjxVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxjt
    public final String b() {
        return "common";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dxjx dxjxVar, fcxy fcxyVar) {
        dxkc dxkcVar;
        dxjx dxjxVarA;
        Object obj;
        if (fcxyVar instanceof dxkc) {
            dxkcVar = (dxkc) fcxyVar;
            int i = dxkcVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxkcVar.d = i - Integer.MIN_VALUE;
            } else {
                dxkcVar = new dxkc(this, fcxyVar);
            }
        }
        Object objC = dxkcVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dxkcVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            dxkf dxkfVar = this.a;
            dxjxVar.getClass();
            if (fbdj.b().length() > 0) {
                ContentResolver contentResolver = dxkfVar.a.getContentResolver();
                contentResolver.getClass();
                long jB = devd.b(contentResolver, "android_id", 0L);
                if (jB != 0) {
                    dxjv dxjvVarG = dxjxVar.g();
                    dxju dxjuVar = dxju.b;
                    String string = Long.toString(jB, 16);
                    string.getClass();
                    dxjvVarG.c(dxjuVar, string);
                    dxju dxjuVar2 = dxju.c;
                    eyds eydsVar = (eyds) eydt.a.createBuilder();
                    eydsVar.getClass();
                    evqs evqsVarA = evqs.A(fbdj.b());
                    eydsVar.copyOnWrite();
                    eydt eydtVar = (eydt) eydsVar.instance;
                    eydtVar.b |= 8;
                    eydtVar.c = evqsVarA;
                    evsn evsnVarBuild = eydsVar.build();
                    evsnVarBuild.getClass();
                    dxjvVarG.c(dxjuVar2, dxgh.a((eydt) evsnVarBuild));
                    dxjxVarA = dxjvVarG.a();
                } else {
                    dxjxVarA = dxjxVar;
                }
                fcsu fcsuVar = this.b.a;
                dxjv dxjvVarG2 = dxjxVarA.g();
                dxju dxjuVar3 = dxju.d;
                Object objB = fcsuVar.b();
                objB.getClass();
                dxjvVarG2.c(dxjuVar3, fcva.aF((Iterable) objB, ",", null, null, null, 62));
                ListenableFuture listenableFutureA = this.c.a(dxjvVarG2.a());
                listenableFutureA.getClass();
                dxkcVar.a = dxjxVar;
                dxkcVar.d = 1;
                objC = fdxs.c(listenableFutureA, dxkcVar);
                obj = dxjxVar;
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = dxkcVar.a;
            fctl.b(objC);
            obj = obj2;
        }
        dxtx dxtxVar = this.d;
        Context context = this.e;
        dxjt dxjtVar = this.c;
        dxjz dxjzVar = (dxjz) objC;
        String packageName = context.getPackageName();
        dxjx dxjxVar2 = (dxjx) obj;
        String path = dxjxVar2.f() == 2 ? dxjxVar2.c().getPath() : "";
        Integer numB = dxjzVar.b();
        ((ecoe) dxtxVar.b.get()).a(packageName, dxjtVar.b(), path, Integer.valueOf(numB != null ? numB.intValue() : -1), dxjw.a(dxjxVar2.f()));
        objC.getClass();
        return objC;
    }
}
