package defpackage;

import com.google.android.rcs.client.messaging.data.ContentType;
import j$.util.function.Consumer$CC;
import j$.util.function.LongConsumer$CC;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class couw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static aucj a(cous cousVar) {
        final atal atalVar = new atal();
        final auci auciVar = (auci) aucj.a.createBuilder();
        coud coudVar = (coud) cousVar;
        String string = coudVar.c.toString();
        auciVar.copyOnWrite();
        aucj aucjVar = (aucj) auciVar.instance;
        string.getClass();
        aucjVar.f = string;
        coudVar.e.ifPresent(new LongConsumer() { // from class: cout
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.LongConsumer
            public final void accept(long j) {
                auci auciVar2 = auciVar;
                auciVar2.copyOnWrite();
                aucj aucjVar2 = (aucj) auciVar2.instance;
                aucj aucjVar3 = aucj.a;
                aucjVar2.d = (int) j;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
                return LongConsumer$CC.$default$andThen(this, longConsumer);
            }
        });
        coudVar.d.ifPresent(new Consumer() { // from class: couu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                auci auciVar2 = auciVar;
                String str = (String) obj;
                auciVar2.copyOnWrite();
                aucj aucjVar2 = (aucj) auciVar2.instance;
                aucj aucjVar3 = aucj.a;
                str.getClass();
                aucjVar2.c = str;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        coudVar.b.ifPresent(new Consumer() { // from class: couv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                aubx aubxVar = (aubx) atalVar.fH().fM((ContentType) obj);
                auci auciVar2 = auciVar;
                auciVar2.copyOnWrite();
                aucj aucjVar2 = (aucj) auciVar2.instance;
                aucj aucjVar3 = aucj.a;
                aubxVar.getClass();
                aucjVar2.e = aubxVar;
                aucjVar2.b |= 1;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return (aucj) auciVar.build();
    }
}
