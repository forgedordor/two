package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.research.xeno.effect.Effect;
import com.google.research.xeno.effect.RemoteAssetManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqjo implements dqiz {
    public final Context a;
    public final fdjx b;
    public final dqiy c;
    public final fdap d;
    private final fdap e;
    private final fdap f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqjo(Context context, fdjx fdjxVar, dqiy dqiyVar) {
        context.getClass();
        fdjxVar.getClass();
        this.a = context;
        this.b = fdjxVar;
        this.c = dqiyVar;
        this.d = new elge(new dqjn(this, null));
        this.e = new elge(new dqjk(this, null));
        this.f = new elge(new dqjh(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqiz
    public final dpxd a(String str) {
        return (dpxd) this.c.e.get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqiz
    public final Integer b(String str) {
        return (Integer) this.c.d.get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqiz
    public final Object c(fcxy fcxyVar) {
        Object objInvoke = this.d.invoke(fcxyVar);
        return objInvoke == fcyl.a ? objInvoke : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r6 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dqiz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        dqji dqjiVar;
        if (fcxyVar instanceof dqji) {
            dqjiVar = (dqji) fcxyVar;
            int i = dqjiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqjiVar.c = i - Integer.MIN_VALUE;
            } else {
                dqjiVar = new dqji(this, fcxyVar);
            }
        }
        Object objInvoke = dqjiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dqjiVar.c;
        if (i2 == 0) {
            fctl.b(objInvoke);
            fdap fdapVar = this.d;
            dqjiVar.c = 1;
            if (fdapVar.invoke(dqjiVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objInvoke);
            objInvoke.getClass();
            return objInvoke;
        }
        fctl.b(objInvoke);
        fdap fdapVar2 = this.e;
        dqjiVar.c = 2;
        objInvoke = fdapVar2.invoke(dqjiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.dqiz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        dqjl dqjlVar;
        String str2;
        fdap fdapVar2;
        Iterator it;
        Object next;
        fdap fdapVar3;
        dbgm dbgmVar;
        exjw exjwVar;
        if (fcxyVar instanceof dqjl) {
            dqjlVar = (dqjl) fcxyVar;
            int i = dqjlVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqjlVar.e = i - Integer.MIN_VALUE;
            } else {
                dqjlVar = new dqjl(this, fcxyVar);
            }
        }
        Object objInvoke = dqjlVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dqjlVar.e;
        if (i2 == 0) {
            fctl.b(objInvoke);
            fdap fdapVar4 = this.d;
            dqjlVar.a = str;
            dqjlVar.b = fdapVar;
            dqjlVar.e = 1;
            if (fdapVar4.invoke(dqjlVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fdapVar2 = (fdap) dqjlVar.b;
                str2 = (String) dqjlVar.a;
                fctl.b(objInvoke);
                it = ((List) objInvoke).iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((dbgj) it.next()).b.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        if (fdbq.f(((dbgm) next).a, str2)) {
                            break;
                        }
                    }
                    dbgm dbgmVar2 = (dbgm) next;
                    if (dbgmVar2 != null) {
                        fdap fdapVar5 = this.f;
                        dqjlVar.a = fdapVar2;
                        dqjlVar.b = dbgmVar2;
                        dqjlVar.e = 3;
                        objInvoke = fdapVar5.invoke(dqjlVar);
                        if (objInvoke != fcylVar) {
                            fdapVar3 = fdapVar2;
                            dbgmVar = dbgmVar2;
                            exjwVar = (exjw) objInvoke;
                            dqjd dqjdVar = new dqjd(fdapVar3);
                            String str3 = dbgi.a;
                            HashMap map = new HashMap();
                            map.put(dbgmVar.a, dbgmVar.c);
                            synchronized (exjwVar) {
                            }
                        }
                        return fcylVar;
                    }
                }
                throw new IllegalArgumentException("Unable to load effect: ".concat(String.valueOf(str2)));
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dbgmVar = (dbgm) dqjlVar.b;
            fdapVar3 = (fdap) dqjlVar.a;
            fctl.b(objInvoke);
            exjwVar = (exjw) objInvoke;
            dqjd dqjdVar2 = new dqjd(fdapVar3);
            String str32 = dbgi.a;
            HashMap map2 = new HashMap();
            map2.put(dbgmVar.a, dbgmVar.c);
            synchronized (exjwVar) {
                for (Map.Entry entry : map2.entrySet()) {
                    String str4 = (String) entry.getKey();
                    exjy exjyVar = (exjy) entry.getValue();
                    Map map3 = exjwVar.a;
                    if (!map3.containsKey(str4) && !exjwVar.b.containsKey(str4)) {
                        map3.put(str4, exjyVar);
                    }
                }
            }
            ArrayList<String> arrayList = new ArrayList(map2.keySet());
            final dbgh dbghVar = new dbgh(dbgmVar, dqjdVar2);
            final HashMap map4 = new HashMap();
            final ArrayList arrayList2 = new ArrayList();
            synchronized (exjwVar) {
                for (String str5 : arrayList) {
                    exjy exjyVar2 = (exjy) exjwVar.a.get(str5);
                    exjf exjfVar = (exjf) exjwVar.b.get(str5);
                    exjd exjdVar = (exjd) exjwVar.c.get(str5);
                    if (exjyVar2 == null && exjfVar == null && exjdVar == null) {
                        arrayList2.add(str5);
                    } else {
                        Effect effect = (Effect) exjwVar.d.get(str5);
                        if (effect != null) {
                            map4.put(str5, effect);
                        } else {
                            ekmj ekmjVar = exjwVar.e;
                            boolean zContainsKey = ((ekbi) ekmjVar).a.containsKey(str5);
                            ekmjVar.t(str5, dbghVar);
                            if (!zContainsKey) {
                                if (exjyVar2 != null) {
                                    RemoteAssetManager remoteAssetManager = exjwVar.f;
                                    exjt exjtVar = new exjt(exjwVar, str5);
                                    int i3 = Effect.d;
                                    String str6 = remoteAssetManager.c;
                                    if (str6 == null) {
                                        Effect.b(exjtVar, null, "RemoteAssetManager sandbox failed to initialize");
                                    } else {
                                        remoteAssetManager.a(new exjm(exjtVar, exjyVar2, str6));
                                    }
                                } else if (exjfVar != null) {
                                    RemoteAssetManager remoteAssetManager2 = exjwVar.f;
                                    exju exjuVar = new exju(exjwVar, str5);
                                    int i4 = Effect.d;
                                    String str7 = remoteAssetManager2.c;
                                    if (str7 == null) {
                                        Effect.b(exjuVar, null, "RemoteAssetManager sandbox failed to initialize");
                                    }
                                    remoteAssetManager2.a(new exjo(exjuVar, exjfVar, str7));
                                } else {
                                    RemoteAssetManager remoteAssetManager3 = exjwVar.f;
                                    exjv exjvVar = new exjv(exjwVar, str5);
                                    int i5 = Effect.d;
                                    String str8 = remoteAssetManager3.c;
                                    if (str8 == null) {
                                        Effect.b(exjvVar, null, "RemoteAssetManager sandbox failed to initialize");
                                    }
                                    remoteAssetManager3.a(new exjq(exjvVar, exjdVar, str8));
                                }
                            }
                        }
                    }
                }
            }
            Runnable runnable = new Runnable() { // from class: exjs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    dbgh dbghVar2;
                    Iterator it3 = arrayList2.iterator();
                    while (true) {
                        dbghVar2 = dbghVar;
                        if (!it3.hasNext()) {
                            break;
                        }
                        String str9 = (String) it3.next();
                        dbghVar2.a(str9, null, String.format("No effect with id: %s", str9));
                    }
                    for (Map.Entry entry2 : map4.entrySet()) {
                        dbghVar2.a((String) entry2.getKey(), (Effect) entry2.getValue(), null);
                    }
                }
            };
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.run();
            } else {
                new Handler(Looper.getMainLooper()).post(runnable);
            }
            return fctx.a;
        }
        fdapVar = (fdap) dqjlVar.b;
        str = (String) dqjlVar.a;
        fctl.b(objInvoke);
        fdap fdapVar6 = this.e;
        dqjlVar.a = str;
        dqjlVar.b = fdapVar;
        dqjlVar.e = 2;
        objInvoke = fdapVar6.invoke(dqjlVar);
        if (objInvoke != fcylVar) {
            fdap fdapVar7 = fdapVar;
            str2 = str;
            fdapVar2 = fdapVar7;
            it = ((List) objInvoke).iterator();
            while (it.hasNext()) {
            }
            throw new IllegalArgumentException("Unable to load effect: ".concat(String.valueOf(str2)));
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqiz
    public final String f(String str) {
        String string;
        Integer num = (Integer) this.c.c.get(str);
        return (num == null || (string = this.a.getString(num.intValue())) == null) ? str : string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dqiz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(exkb exkbVar, fcxy fcxyVar) throws Throwable {
        dqje dqjeVar;
        if (fcxyVar instanceof dqje) {
            dqjeVar = (dqje) fcxyVar;
            int i = dqjeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqjeVar.c = i - Integer.MIN_VALUE;
            } else {
                dqjeVar = new dqje(this, fcxyVar);
            }
        }
        Object obj = dqjeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dqjeVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdap fdapVar = this.d;
            dqjeVar.d = (exiz) exkbVar;
            dqjeVar.c = 1;
            if (fdapVar.invoke(dqjeVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            exkbVar = dqjeVar.d;
            fctl.b(obj);
        }
        return new exkx(exkbVar);
    }
}
