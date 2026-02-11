package defpackage;

import java.util.concurrent.ConcurrentMap;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vts {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/analytics/attachment/EmojiUsageCacheAccessor");
    private final ConcurrentMap b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vts(ConcurrentMap concurrentMap) {
        concurrentMap.getClass();
        this.b = concurrentMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgp a() {
        return ekfv.e(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        ekrw ekrwVarF = a.f();
        ekrwVarF.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/analytics/attachment/EmojiUsageCacheAccessor", "clearCachedEmojiUsage", 21, "EmojiUsageCacheAccessor.kt")).q("EmojiUsageCacheAccessor clearing cached emoji usage.");
        this.b.clear();
    }
}
