package defpackage;

import android.content.Context;
import android.os.LocaleList;
import com.google.android.libraries.inputmethod.emoji.search.EmojiSearchJniImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnny implements dnnu {
    private static final ekrg f = ekrg.c("com/google/android/libraries/compose/emoji/search/gboard/GboardEmojiSearch");
    public final dnkk a;
    public final AtomicBoolean b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;
    public final dnog e;
    private final Context g;
    private final eosc h;
    private final fdjx i;
    private final dnoe j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnny(Context context, eosc eoscVar, fdjx fdjxVar, dnoe dnoeVar, dnkk dnkkVar, dnog dnogVar) {
        context.getClass();
        eoscVar.getClass();
        fdjxVar.getClass();
        dnkkVar.getClass();
        this.g = context;
        this.h = eoscVar;
        this.i = fdjxVar;
        this.j = dnoeVar;
        this.a = dnkkVar;
        this.e = dnogVar;
        this.b = new AtomicBoolean();
        this.c = new AtomicBoolean();
        this.d = new AtomicBoolean();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cc, code lost:
    
        if (defpackage.fdxs.c(r12, r0) != r1) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dnnu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, fcxy fcxyVar) throws Throwable {
        dnnw dnnwVar;
        Object obj;
        ListenableFuture listenableFutureSubmit;
        if (fcxyVar instanceof dnnw) {
            dnnwVar = (dnnw) fcxyVar;
            int i = dnnwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnnwVar.d = i - Integer.MIN_VALUE;
            } else {
                dnnwVar = new dnnw(this, fcxyVar);
            }
        }
        Object objB = dnnwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dnnwVar.d;
        boolean z = false;
        try {
        } catch (Throwable th) {
            ((ekrd) ((ekrd) f.i()).g(th).h("com/google/android/libraries/compose/emoji/search/gboard/GboardEmojiSearch", "enable", 72, "GboardEmojiSearch.kt")).q("Fatal error during emoji search initialization. No result will be returned.");
        }
        if (i2 == 0) {
            fctl.b(objB);
            dnoe dnoeVar = this.j;
            LocaleList locales = this.g.getResources().getConfiguration().getLocales();
            locales.getClass();
            fcww fcwwVar = new fcww((byte[]) null);
            int size = locales.size();
            for (int i3 = 0; i3 < size; i3++) {
                Locale locale = locales.get(i3);
                locale.getClass();
                fcwwVar.add(locale);
            }
            List listA = fcva.a(fcwwVar);
            dnnwVar.a = context;
            dnnwVar.d = 1;
            objB = dnoeVar.b(context, listA, dnnwVar);
            obj = context;
            if (objB == fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            z = true;
            this.c.set(!z);
            this.b.set(true);
            return fctx.a;
        }
        Object obj2 = dnnwVar.a;
        fctl.b(objB);
        obj = obj2;
        Iterable iterable = (Iterable) objB;
        final ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((File) it.next()).getPath());
        }
        eosc eoscVar = this.h;
        if (arrayList.isEmpty()) {
            listenableFutureSubmit = eork.h(new IllegalArgumentException("filePaths should not be empty."));
        } else {
            final Context context2 = (Context) obj;
            listenableFutureSubmit = eoscVar.submit(new Callable() { // from class: drsq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context3 = context2;
                    List<String> list = arrayList;
                    for (String str : list) {
                        File file = new File(str);
                        if (!file.exists()) {
                            throw new IllegalArgumentException(String.format("filePath: %s doesn't exist", str));
                        }
                        if (!file.isFile()) {
                            throw new IllegalArgumentException(String.format("filePath: %s is not a file", str));
                        }
                    }
                    if (!EmojiSearchJniImpl.b && !EmojiSearchJniImpl.c) {
                        synchronized (drsp.class) {
                            EmojiSearchJniImpl.c = true;
                            drss.a(context3);
                            EmojiSearchJniImpl.b = true;
                            EmojiSearchJniImpl.nativeInit();
                        }
                    }
                    EmojiSearchJniImpl.nativeLoadData((String[]) list.toArray(new String[0]));
                    return null;
                }
            });
        }
        listenableFutureSubmit.getClass();
        dnnwVar.a = null;
        dnnwVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnnu
    public final Object b(String str, fcxy fcxyVar) {
        return fdin.a(this.i.hE(), new dnnx(this, str, null), fcxyVar);
    }
}
