package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egax {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static ListenableFuture a(List list, ejwm ejwmVar, Executor executor) {
        ListenableFuture listenableFutureA;
        Object objQ;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                listenableFutureA = ((eooy) it.next()).a();
            } catch (Exception e) {
                ListenableFuture listenableFutureH = eork.h(e);
                if (arrayList.isEmpty()) {
                    return listenableFutureH;
                }
                arrayList.add(listenableFutureH);
            }
            if (listenableFutureA.isDone()) {
                try {
                    objQ = eork.q(listenableFutureA);
                } catch (ExecutionException unused) {
                    if (!arrayList.isEmpty()) {
                        arrayList.add(listenableFutureA);
                    }
                }
                if (listenableFutureA.isCancelled() || ejwmVar.a(objQ)) {
                    if (arrayList.isEmpty()) {
                        return listenableFutureA;
                    }
                    arrayList.add(listenableFutureA);
                    final egaw egawVar = new egaw(arrayList, ejwmVar, executor);
                    ejwl.l(egawVar.d != -1);
                    ListenableFuture listenableFutureB = egawVar.b();
                    listenableFutureB.b(new Runnable() { // from class: egav
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i = 0;
                            while (true) {
                                egaw egawVar2 = egawVar;
                                if (i >= egawVar2.b) {
                                    return;
                                }
                                ((ListenableFuture) egawVar2.a.get(i)).cancel(true);
                                i++;
                            }
                        }
                    }, egawVar.c);
                    return listenableFutureB;
                }
            } else {
                arrayList.add(listenableFutureA);
            }
        }
        final egaw egawVar2 = new egaw(arrayList, ejwmVar, executor);
        ejwl.l(egawVar2.d != -1);
        ListenableFuture listenableFutureB2 = egawVar2.b();
        listenableFutureB2.b(new Runnable() { // from class: egav
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                int i = 0;
                while (true) {
                    egaw egawVar22 = egawVar2;
                    if (i >= egawVar22.b) {
                        return;
                    }
                    ((ListenableFuture) egawVar22.a.get(i)).cancel(true);
                    i++;
                }
            }
        }, egawVar2.c);
        return listenableFutureB2;
    }
}
