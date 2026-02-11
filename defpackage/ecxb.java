package defpackage;

import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecxb implements ecxa {
    public final ecxi a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecxb(final ecxi ecxiVar) {
        this.a = ecxiVar;
        if (ecxiVar.e) {
            return;
        }
        final ListenableFuture listenableFutureSubmit = ecxiVar.c.submit(new Callable() { // from class: ecxe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x0005 */
            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:6:0x0022 */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
            /* JADX WARN: Type inference failed for: r0v0, types: [ecxi] */
            /* JADX WARN: Type inference failed for: r0v14 */
            /* JADX WARN: Type inference failed for: r0v15 */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v6, types: [java.io.InputStream] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() throws Throwable {
                Throwable th;
                IOException e;
                InputStream inputStreamOpenRawResource;
                exbu exbuVar;
                ecxh ecxhVar;
                ?? r0 = ecxiVar;
                InputStream inputStream = null;
                try {
                    try {
                        inputStreamOpenRawResource = r0.b.getResources().openRawResource(R.raw.monogram_data_pb);
                        try {
                            exbuVar = (exbu) exbu.a.getParserForType().g(inputStreamOpenRawResource);
                            r0 = inputStreamOpenRawResource;
                        } catch (IOException e2) {
                            e = e2;
                            ((ekrd) ((ekrd) ((ekrd) ecxi.a.i()).g(e)).h("com/google/android/libraries/toolkit/monogram/impl/MonogramData", "createPrefixToMonogramMap", 98, "MonogramData.java")).q("Error reading config, using defaults.");
                            exbuVar = exbu.a;
                            r0 = inputStreamOpenRawResource;
                            eled.a(r0);
                            Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(exbuVar.b);
                            ecxh ecxhVar2 = new ecxh(mapUnmodifiableMap.size());
                            while (r0.hasNext()) {
                            }
                            return ecxhVar2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = r0;
                        eled.a(inputStream);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    inputStreamOpenRawResource = null;
                } catch (Throwable th3) {
                    th = th3;
                    eled.a(inputStream);
                    throw th;
                }
                eled.a(r0);
                Map mapUnmodifiableMap2 = DesugarCollections.unmodifiableMap(exbuVar.b);
                ecxh ecxhVar22 = new ecxh(mapUnmodifiableMap2.size());
                for (Map.Entry entry : mapUnmodifiableMap2.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = ((String) entry.getValue()).isEmpty() ? str : (String) entry.getValue();
                    ecxg ecxgVar = null;
                    for (char c : str.toCharArray()) {
                        if (ecxgVar == null) {
                            ecxhVar = ecxhVar22;
                        } else {
                            if (ecxgVar.a == null) {
                                ecxgVar.a = new ecxh();
                            }
                            ecxhVar = ecxgVar.a;
                        }
                        Character chValueOf = Character.valueOf(c);
                        ecxg ecxgVar2 = (ecxg) ecxhVar.get(chValueOf);
                        if (ecxgVar2 == null) {
                            ecxgVar2 = new ecxg();
                            ecxhVar.put(chValueOf, ecxgVar2);
                        }
                        ecxgVar = ecxgVar2;
                    }
                    ecxgVar.b = str2;
                }
                return ecxhVar22;
            }
        });
        listenableFutureSubmit.b(new Runnable() { // from class: ecxf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ecxiVar.d.set((ecxh) eork.q(listenableFutureSubmit));
                } catch (ExecutionException e) {
                    throw new RuntimeException(e);
                }
            }
        }, eoqg.a);
        ecxiVar.e = true;
    }
}
