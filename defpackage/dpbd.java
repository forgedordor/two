package defpackage;

import com.google.android.libraries.compose.tenor.rest.MediaResult;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class dpbd extends fdbo implements fdap {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpbd(Object obj) {
        super(1, obj, dpbb.class, "stickerFromMediaResult", "stickerFromMediaResult(Lcom/google/android/libraries/compose/tenor/rest/MediaResult;)Lcom/google/android/libraries/compose/sticker/data/StickerMedia;", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MediaResult mediaResult = (MediaResult) obj;
        mediaResult.getClass();
        return dpbb.b(mediaResult);
    }
}
