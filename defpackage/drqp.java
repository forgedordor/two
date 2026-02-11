/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import com.google.common.util.concurrent.ListenableFuture;

final class drqp
implements eora {
    final ListenableFuture a;
    final ListenableFuture b;
    final drpv c;
    final drqt d;

    public drqp(drqt drqt2, ListenableFuture listenableFuture, ListenableFuture listenableFuture2, drpv drpv2) {
        this.a = listenableFuture;
        this.b = listenableFuture2;
        this.c = drpv2;
        this.d = drqt2;
    }

    @Override
    public final void hi(Throwable throwable) {
        a.o(drqt.a.j(), "Emoji picker data loading failed", "com/google/android/libraries/inputmethod/emoji/picker/EmojiPickerController$5", "onFailure", '\u0381', "EmojiPickerController.java", throwable);
    }
}
