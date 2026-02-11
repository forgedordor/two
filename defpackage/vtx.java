package defpackage;

import android.content.Context;
import j$.util.concurrent.ConcurrentMap;
import j$.util.function.BiFunction$CC;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiFunction;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vtx implements dnhm {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/analytics/attachment/EmojiUsageLogger");
    private final Context b;
    private final ConcurrentMap c;
    private final airm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vtx(Context context, ConcurrentMap concurrentMap, airm airmVar) {
        context.getClass();
        concurrentMap.getClass();
        this.b = context;
        this.c = concurrentMap;
        this.d = airmVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: airm.b(airm, int, emop, java.lang.Integer, java.lang.Integer, int):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void d(int i, vtr vtrVar, Integer num) {
        Integer num2;
        emnc emncVarA = emnb.a((emoo) emop.a.createBuilder());
        int i2 = vtrVar.b;
        vtz.b(emncVarA, i2);
        vtp.a(emncVarA, i2, Boolean.valueOf(vtrVar.a));
        emop emopVarA = emncVarA.a();
        if (num != null) {
            num.intValue();
            num2 = i2 == 3 ? null : num;
        }
        airm.b(this.d, i, emopVarA, null, num2, 20);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhm
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        dnnp dnnpVar = (dnnp) obj;
        final vtr vtrVarA = vtq.a(dnnpVar, aiuw.a(this.b));
        ekrw ekrwVarF = a.f();
        ekrwVarF.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/analytics/attachment/EmojiUsageLogger", "onAddedToDraft", 34, "EmojiUsageLogger.kt")).t("EmojiUsageLogger.onAddedToDraft %s", vtrVarA);
        final fdat fdatVar = new fdat() { // from class: vtv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj2, Object obj3) {
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                num.getClass();
                num2.getClass();
                if (num.intValue() > 0) {
                    return Integer.valueOf(num.intValue() + num2.intValue());
                }
                throw new IllegalArgumentException("EmojiUsage added to draft but has non-positive cache value " + num + ": " + vtrVarA);
            }
        };
        ConcurrentMap.EL.merge(this.c, vtrVarA, 1, new BiFunction() { // from class: vtw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ BiFunction andThen(Function function) {
                return BiFunction$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj2, Object obj3) {
                return fdatVar.a(obj2, obj3);
            }
        });
        d(2, vtrVarA, dnnpVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhm
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        dnnp dnnpVar = (dnnp) obj;
        final vtr vtrVarA = vtq.a(dnnpVar, aiuw.a(this.b));
        ekrg ekrgVar = a;
        ekrw ekrwVarF = ekrgVar.f();
        ekrz ekrzVar = eksq.a;
        ekrwVarF.X(ekrzVar, "BugleComposeRow2");
        ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/analytics/attachment/EmojiUsageLogger", "onRemovedFromDraft", 47, "EmojiUsageLogger.kt")).t("EmojiUsageLogger.onRemovedFromDraft %s", vtrVarA);
        final fdce fdceVar = new fdce();
        final fdat fdatVar = new fdat() { // from class: vtt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj2, Object obj3) {
                int iIntValue = ((Integer) obj3).intValue();
                if (iIntValue > 0) {
                    fdceVar.a = true;
                    Integer numValueOf = Integer.valueOf(iIntValue - 1);
                    if (numValueOf.intValue() > 0) {
                        return numValueOf;
                    }
                    return null;
                }
                throw new IllegalArgumentException("EmojiUsage removed from draft but has non-positive cache value " + iIntValue + ": " + vtrVarA);
            }
        };
        ConcurrentMap.EL.computeIfPresent(this.c, vtrVarA, new BiFunction() { // from class: vtu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ BiFunction andThen(Function function) {
                return BiFunction$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj2, Object obj3) {
                return fdatVar.a(obj2, obj3);
            }
        });
        if (!fdceVar.a) {
            ekrw ekrwVarJ = ekrgVar.j();
            ekrwVarJ.X(ekrzVar, "BugleComposeRow2");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/analytics/attachment/EmojiUsageLogger", "onRemovedFromDraft", 58, "EmojiUsageLogger.kt")).t("EmojiUsage removed from draft but was not in cache: %s", vtrVarA);
        }
        d(4, vtrVarA, dnnpVar.c);
    }

    @Override // defpackage.dnhm
    public final void b(List list) {
    }
}
