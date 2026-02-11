package defpackage;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqxw {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/util/media/video/transformer/MetadataExtractor");
    public final fcyh a;
    private final Context c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqxw(Context context, fcyh fcyhVar) {
        context.getClass();
        fcyhVar.getClass();
        this.c = context;
        this.a = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final MediaFormat c(MediaExtractor mediaExtractor) {
        cqxv cqxvVar = cqxv.a;
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
            trackFormat.getClass();
            if (((Boolean) cqxvVar.invoke(trackFormat.getString("mime"))).booleanValue()) {
                ekrw ekrwVarH = b.h();
                ekrwVarH.X(eksq.a, "BugleTranscoding");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/media/video/transformer/MetadataExtractor", "selectFirstTrackByType", 112, "MetadataExtractor.kt")).w("format for track %s is %s", i, trackFormat);
                mediaExtractor.selectTrack(i);
                return trackFormat;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, fcxy fcxyVar) throws Throwable {
        cqxr cqxrVar;
        if (fcxyVar instanceof cqxr) {
            cqxrVar = (cqxr) fcxyVar;
            int i = cqxrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cqxrVar.c = i - Integer.MIN_VALUE;
            } else {
                cqxrVar = new cqxr(this, fcxyVar);
            }
        }
        Object objA = cqxrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cqxrVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.a);
            cqxq cqxqVar = new cqxq(null, this, uri);
            cqxrVar.c = 1;
            objA = fdin.a(fcyhVarA, cqxqVar, cqxrVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(Uri uri, fdap fdapVar) throws IOException {
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(this.c, uri, (Map<String, String>) null);
        try {
            try {
                return fdapVar.invoke(mediaExtractor);
            } catch (IOException e) {
                throw new cqxm("Error during setDataSource for MediaExtractor", e);
            }
        } finally {
            mediaExtractor.release();
        }
    }
}
