package j$.lang;

import java.util.Iterator;
import java.util.function.Consumer;

/* renamed from: j$.lang.Iterable$-CC, reason: invalid class name */
/* loaded from: classes9.dex */
public final /* synthetic */ class Iterable$CC {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void $default$forEach(Iterable iterable, Consumer consumer) {
        consumer.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            consumer.accept(it.next());
        }
    }
}
