package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ljz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:? */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0081 -> B:24:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0084 -> B:24:0x0064). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, lkj lkjVar, fcxy fcxyVar) throws Throwable {
        ljw ljwVar;
        List list2;
        fdci fdciVar;
        ?? it;
        Throwable th;
        if (fcxyVar instanceof ljw) {
            ljwVar = (ljw) fcxyVar;
            int i = ljwVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ljwVar.e = i - Integer.MIN_VALUE;
            } else {
                ljwVar = new ljw(this, fcxyVar);
            }
        }
        Object obj = ljwVar.c;
        Object obj2 = fcyl.a;
        int i2 = ljwVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            ArrayList arrayList = new ArrayList();
            fdat ljyVar = new ljy(list, arrayList, null);
            ljwVar.a = arrayList;
            ljwVar.e = 1;
            if (lkjVar.a(ljyVar, ljwVar) != obj2) {
                list2 = arrayList;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = ljwVar.b;
            fdciVar = (fdci) ljwVar.a;
            try {
                fctl.b(obj);
                it = it;
            } catch (Throwable th2) {
                Object obj3 = fdciVar.a;
                if (obj3 == null) {
                    fdciVar.a = th2;
                    it = it;
                } else {
                    fcsw.a((Throwable) obj3, th2);
                    it = it;
                }
            }
            while (it.hasNext()) {
                fdap fdapVar = (fdap) it.next();
                ljwVar.a = fdciVar;
                ljwVar.b = it;
                ljwVar.e = 2;
                if (fdapVar.invoke(ljwVar) == obj2) {
                    return obj2;
                }
            }
            th = (Throwable) fdciVar.a;
            if (th != null) {
                return fctx.a;
            }
            throw th;
        }
        list2 = (List) ljwVar.a;
        fctl.b(obj);
        fdciVar = new fdci();
        it = list2.iterator();
        while (it.hasNext()) {
        }
        th = (Throwable) fdciVar.a;
        if (th != null) {
        }
    }
}
