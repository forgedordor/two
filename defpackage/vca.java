package defpackage;

import j$.nio.channels.DesugarChannels;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;
import org.tensorflow.lite.support.text.tokenizers.SentencePieceTokenizer;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vca implements fdat {
    public static final vca a = new vca();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        FileInputStream fileInputStream = (FileInputStream) obj2;
        if (fileInputStream == null) {
            return null;
        }
        FileChannel fileChannelConvertMaybeLegacyFileChannelFromLibrary = DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(fileInputStream.getChannel());
        return new SentencePieceTokenizer(fileChannelConvertMaybeLegacyFileChannelFromLibrary.map(FileChannel.MapMode.READ_ONLY, 0L, fileChannelConvertMaybeLegacyFileChannelFromLibrary.size()));
    }
}
