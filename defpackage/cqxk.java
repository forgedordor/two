package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import android.view.Surface;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.time.Duration;
import j$.util.Optional;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqxk {
    private static final double n = TimeUnit.SECONDS.toMicros(1);
    public MediaExtractor a;
    public MediaExtractor b;
    public cqwm c;
    public cqwq d;
    public MediaCodec e;
    public MediaCodec f;
    public MediaCodec g;
    public MediaCodec h;
    public MediaMuxer i;
    public volatile boolean j;
    public long k;
    public final Context l;
    public final cqxn m;
    private MediaCodecInfo q;
    private MediaCodecInfo r;
    private MediaFormat s;
    private MediaFormat t;
    private dzub v;
    private final cogw w;
    private final fcsu x;
    private double o = 0.03d;
    private double p = 0.9d;
    private int u = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqxk(Context context, cqxn cqxnVar, cogw cogwVar, fcsu fcsuVar) {
        this.l = context;
        this.m = cqxnVar;
        this.w = cogwVar;
        this.x = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Optional a(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (ejuf.e(str2, str)) {
                        return Optional.of(codecInfoAt);
                    }
                }
            }
        }
        return Optional.empty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(MediaCodec mediaCodec) {
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                mediaCodec.release();
            } catch (IllegalStateException e) {
                ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "release", (char) 896, "VideoTranscoder.java")).q("Error releasing codec");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(MediaExtractor mediaExtractor) {
        if (mediaExtractor != null) {
            mediaExtractor.release();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int e(MediaFormat mediaFormat, String str) throws cqxm {
        if (mediaFormat.containsKey(str)) {
            return mediaFormat.getInteger(str);
        }
        this.m.r(9);
        throw new cqxm("Required key " + str + " not found in " + String.valueOf(mediaFormat));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final MediaExtractor f(Uri uri) throws IOException {
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(this.l, uri, (Map<String, String>) null);
        return mediaExtractor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final MediaMuxer g(File file) throws cqxm {
        try {
            return new MediaMuxer(file.getAbsolutePath(), 0);
        } catch (IOException | NoClassDefFoundError e) {
            this.m.r(6);
            throw new cqxm("Failed to create muxer", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(cqwp cqwpVar) throws MediaCodec.CryptoException {
        eksp ekspVar;
        MediaCodec mediaCodec;
        long j;
        cqwq cqwqVar;
        cqwo cqwoVar;
        MediaCodec mediaCodec2;
        int iDequeueInputBuffer;
        if (!cqwpVar.g && ((cqwpVar.h == null || cqwpVar.m) && (iDequeueInputBuffer = (mediaCodec2 = (cqwoVar = cqwpVar.e).a).dequeueInputBuffer(10000L)) != -1)) {
            ByteBuffer byteBuffer = cqwoVar.c[iDequeueInputBuffer];
            MediaExtractor mediaExtractor = cqwpVar.a;
            int sampleData = mediaExtractor.readSampleData(byteBuffer, 0);
            long sampleTime = mediaExtractor.getSampleTime();
            if (sampleData >= 0) {
                mediaCodec2.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, sampleTime, mediaExtractor.getSampleFlags());
            }
            cqwpVar.g = !mediaExtractor.advance();
            ((eksl) cqxo.a.o().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "extract", 111, "MediaTrackPipeline.java")).J("extract(track= %s, size= %s, presentationTime: %s (%s)", Integer.valueOf(cqwpVar.f), Integer.valueOf(sampleData), Long.valueOf(sampleTime), Long.valueOf(mediaExtractor.getSampleTime() - sampleTime));
            if (cqwpVar.g) {
                mediaCodec2.queueInputBuffer(mediaCodec2.dequeueInputBuffer(10000L), 0, 0, 0L, 4);
            }
        }
        if (cqwpVar.b == null || (cqwqVar = cqwpVar.c) == null) {
            cqwo cqwoVar2 = cqwpVar.e;
            if (!cqwoVar2.e && cqwpVar.i == -1 && (cqwpVar.h == null || cqwpVar.m)) {
                MediaCodec mediaCodec3 = cqwoVar2.a;
                MediaCodec.BufferInfo bufferInfo = cqwoVar2.b;
                int iDequeueOutputBuffer = mediaCodec3.dequeueOutputBuffer(bufferInfo, 10000L);
                eksp ekspVar2 = cqxo.a;
                ((eksl) ekspVar2.o().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaBuffers", 141, "MediaTrackPipeline.java")).I("dequeOutputBuffer(track= %s, size=%s...):%s", Integer.valueOf(cqwpVar.f), Integer.valueOf(bufferInfo.size), Integer.valueOf(iDequeueOutputBuffer));
                if (iDequeueOutputBuffer == -1) {
                    ((eksl) ekspVar2.o().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaBuffers", 145, "MediaTrackPipeline.java")).q("MediaCodec.INFO_TRY_AGAIN_LATER");
                } else if (iDequeueOutputBuffer == -3) {
                    cqwoVar2.d = mediaCodec3.getOutputBuffers();
                } else if (iDequeueOutputBuffer == -2) {
                    MediaFormat outputFormat = mediaCodec3.getOutputFormat();
                    if (outputFormat.containsKey("sample-rate")) {
                        cqwpVar.n = outputFormat.getInteger("sample-rate");
                    }
                    if (outputFormat.containsKey("channel-count")) {
                        cqwpVar.o = outputFormat.getInteger("channel-count");
                    }
                    ((eksl) ekspVar2.o().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaBuffers", 158, "MediaTrackPipeline.java")).w("transcodeViaBuffers: track %s decoder output format changed to %s", cqwpVar.f, outputFormat);
                } else if ((bufferInfo.flags & 2) != 0) {
                    mediaCodec3.releaseOutputBuffer(iDequeueOutputBuffer, false);
                } else {
                    cqwpVar.i = iDequeueOutputBuffer;
                }
            }
            if (cqwpVar.i != -1) {
                cqwo cqwoVar3 = cqwpVar.d;
                MediaCodec mediaCodec4 = cqwoVar3.a;
                int iDequeueInputBuffer2 = mediaCodec4.dequeueInputBuffer(10000L);
                cqwpVar.j = iDequeueInputBuffer2;
                if (iDequeueInputBuffer2 != -1) {
                    MediaCodec.BufferInfo bufferInfo2 = cqwoVar2.b;
                    int i = bufferInfo2.size - bufferInfo2.offset;
                    eksp ekspVar3 = cqxo.a;
                    ((eksl) ekspVar3.o().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaBuffers", 177, "MediaTrackPipeline.java")).I("bytesQueued=%s, size= %s, offset=%s", Integer.valueOf(i), Integer.valueOf(bufferInfo2.size), Integer.valueOf(bufferInfo2.offset));
                    ejwl.b(cqwpVar.o > 0, "audioChannelCount can't smaller than 1");
                    ejwl.b(cqwpVar.n > 0, "audioSampleRate can't be smaller than 1");
                    long j2 = bufferInfo2.presentationTimeUs;
                    if (cqwpVar.n <= 0 || cqwpVar.o <= 0) {
                        ekspVar = ekspVar3;
                        mediaCodec = mediaCodec4;
                    } else {
                        ekspVar = ekspVar3;
                        mediaCodec = mediaCodec4;
                        double d = cqwpVar.n * cqwpVar.o;
                        long micros = (long) (bufferInfo2.offset * (TimeUnit.SECONDS.toMicros(1L) / (d + d)));
                        ((eksl) ekspVar.o().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaBuffers", 190, "MediaTrackPipeline.java")).z("presentationTime=%s, delta=%s", j2, micros);
                        j2 += micros;
                    }
                    long j3 = j2;
                    ByteBuffer byteBuffer2 = cqwoVar3.c[cqwpVar.j];
                    ByteBuffer byteBufferDuplicate = cqwoVar2.d[cqwpVar.i].duplicate();
                    byteBufferDuplicate.position(bufferInfo2.offset);
                    int iMin = Math.min(byteBuffer2.capacity(), i);
                    byteBufferDuplicate.limit(bufferInfo2.offset + iMin);
                    byteBuffer2.position(0);
                    byteBuffer2.put(byteBufferDuplicate);
                    ((eksl) ekspVar.o().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaBuffers", BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED, "MediaTrackPipeline.java")).I("queueInputBuffer( %s): size=%s, presentationTime=%s", Integer.valueOf(cqwpVar.f), Integer.valueOf(iMin), Long.valueOf(j3));
                    if (j3 <= 0 || j3 >= cqwpVar.k) {
                        j = j3;
                    } else {
                        ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaBuffers", 207, "MediaTrackPipeline.java")).z("presentationTime out of sequence? %s < %s", j3, cqwpVar.k);
                        j = cqwpVar.k;
                    }
                    cqwpVar.k = Math.max(j, cqwpVar.k);
                    if (iMin > 0) {
                        mediaCodec.queueInputBuffer(cqwpVar.j, 0, iMin, j, bufferInfo2.flags);
                        cqwpVar.j = -1;
                        ((eksl) ekspVar.o().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaBuffers", 225, "MediaTrackPipeline.java")).v("track %s queueinput %s s", cqwpVar.f, TimeUnit.MICROSECONDS.toSeconds(j));
                    } else {
                        ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaBuffers", 229, "MediaTrackPipeline.java")).r("track %s defer EOS", cqwpVar.f);
                    }
                    if (bufferInfo2.offset + iMin < bufferInfo2.size) {
                        bufferInfo2.offset += iMin;
                    } else {
                        cqwoVar2.a.releaseOutputBuffer(cqwpVar.i, false);
                        cqwpVar.i = -1;
                        if ((bufferInfo2.flags & 4) != 0) {
                            cqwoVar2.e = true;
                        }
                    }
                }
            }
        } else {
            cqwo cqwoVar4 = cqwpVar.e;
            if (!cqwoVar4.e && (cqwpVar.h == null || cqwpVar.m)) {
                MediaCodec mediaCodec5 = cqwoVar4.a;
                MediaCodec.BufferInfo bufferInfo3 = cqwoVar4.b;
                int iDequeueOutputBuffer2 = mediaCodec5.dequeueOutputBuffer(bufferInfo3, 10000L);
                ((eksl) cqxo.a.o().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaSurfaces", 268, "MediaTrackPipeline.java")).I("dequeOutputBuffer(track= %s, size=%s...): %s", Integer.valueOf(cqwpVar.f), Integer.valueOf(bufferInfo3.size), Integer.valueOf(iDequeueOutputBuffer2));
                if (iDequeueOutputBuffer2 >= 0) {
                    if ((bufferInfo3.flags & 2) != 0) {
                        mediaCodec5.releaseOutputBuffer(iDequeueOutputBuffer2, false);
                    } else {
                        boolean z = bufferInfo3.size != 0;
                        mediaCodec5.releaseOutputBuffer(iDequeueOutputBuffer2, z);
                        if (z) {
                            Object obj = cqwqVar.d;
                            synchronized (obj) {
                                while (!cqwqVar.f) {
                                    try {
                                        obj.wait(cqwq.a);
                                    } catch (InterruptedException e) {
                                        ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e)).h("com/google/android/apps/messaging/shared/util/media/video/OutputSurface", "awaitNewImage", 78, "OutputSurface.java")).q("Unexpected exception");
                                    }
                                    if (!cqwqVar.f) {
                                        throw new RuntimeException("Surface frame wait timed out");
                                    }
                                }
                                cqwqVar.f = false;
                            }
                            cqwqVar.b.updateTexImage();
                            cqwq cqwqVar2 = cqwpVar.c;
                            cqwr cqwrVar = cqwqVar2.e;
                            float[] fArr = cqwrVar.c;
                            cqwqVar2.b.getTransformMatrix(fArr);
                            GLES20.glClearColor(0.0f, 1.0f, 0.0f, 1.0f);
                            GLES20.glClear(16640);
                            GLES20.glUseProgram(cqwrVar.d);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, cqwrVar.e);
                            FloatBuffer floatBuffer = cqwrVar.a;
                            floatBuffer.position(0);
                            GLES20.glVertexAttribPointer(cqwrVar.h, 3, 5126, false, 20, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(cqwrVar.h);
                            floatBuffer.position(3);
                            GLES20.glVertexAttribPointer(cqwrVar.i, 2, 5126, false, 20, (Buffer) floatBuffer);
                            GLES20.glEnableVertexAttribArray(cqwrVar.i);
                            float[] fArr2 = cqwrVar.b;
                            Matrix.setIdentityM(fArr2, 0);
                            GLES20.glUniformMatrix4fv(cqwrVar.f, 1, false, fArr2, 0);
                            GLES20.glUniformMatrix4fv(cqwrVar.g, 1, false, fArr, 0);
                            if (!cqwrVar.n) {
                                GLES20.glUniform1f(cqwrVar.j, cqwrVar.l);
                                GLES20.glUniform1f(cqwrVar.k, cqwrVar.m);
                            }
                            GLES20.glDrawArrays(5, 0, 4);
                            GLES20.glFinish();
                            cqwm cqwmVar = cqwpVar.b;
                            MediaCodec.BufferInfo bufferInfo4 = cqwpVar.e.b;
                            EGLExt.eglPresentationTimeANDROID(cqwmVar.a, cqwmVar.c, bufferInfo4.presentationTimeUs * 1000);
                            EGL14.eglSwapBuffers(cqwmVar.a, cqwmVar.c);
                            ((eksl) cqxo.a.o().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaSurfaces", 290, "MediaTrackPipeline.java")).v("track %s queueinput %s s", cqwpVar.f, TimeUnit.MICROSECONDS.toSeconds(bufferInfo4.presentationTimeUs));
                        }
                        cqwo cqwoVar5 = cqwpVar.e;
                        if ((cqwoVar5.b.flags & 4) != 0) {
                            cqwoVar5.e = true;
                            ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/MediaTrackPipeline", "transcodeViaSurfaces", 297, "MediaTrackPipeline.java")).r("track %s signaling EOS", cqwpVar.f);
                            cqwpVar.d.a.signalEndOfInputStream();
                        }
                    }
                }
            }
        }
        if (cqwpVar.c()) {
            return;
        }
        cqwpVar.b(this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int i(MediaFormat mediaFormat) {
        if (mediaFormat.containsKey("rotation-degrees")) {
            return mediaFormat.getInteger("rotation-degrees");
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int j(MediaExtractor mediaExtractor) {
        int i = 0;
        while (i < 5 && mediaExtractor.advance()) {
            i++;
        }
        return i;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:210:0x0601 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:223:0x0623 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:343:0x08d6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:345:0x08d8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:351:0x08e9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:538:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:614:0x0636 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(19:59|(1:61)(18:62|(3:64|595|65)|67|(1:69)(1:70)|71|(1:76)(1:75)|77|78|586|79|(1:81)(1:82)|83|84|521|(16:97|98|(1:100)(1:102)|103|(2:105|(2:107|(2:109|115)(3:110|114|115))(3:111|(1:113)(1:114)|115))(1:116)|117|(2:119|120)(1:122)|123|124|(2:126|(6:128|132|133|(1:137)|138|(35:140|561|141|142|(3:144|543|145)(2:149|150)|151|152|(1:159)(1:158)|(1:161)|162|163|(1:165)(1:166)|167|(1:171)|172|173|(1:175)(29:554|177|597|178|519|179|180|572|181|(3:182|(9:184|185|590|186|187|593|188|189|(2:613|191)(13:192|537|193|194|541|195|196|533|197|198|527|199|(1:612)(2:206|(3:208|209|616)(1:615))))(2:227|614)|228)|(1:203)|204|250|(8:252|253|497|254|255|575|256|257)(1:273)|274|(5:552|277|(7:281|(1:283)(2:284|(1:286)(4:287|(1:289)|290|(1:292)))|293|(1:297)|298|(1:611)(2:302|609)|303)(1:608)|275|517)|607|306|505|307|308|(2:310|(1:315)(1:314))(0)|316|(1:318)(1:(1:320))|321|(1:325)|326|327|328)|176|250|(0)(0)|274|(2:275|517)|607|306|505|307|308|(0)(0)|316|(0)(0)|321|(2:323|325)|326|327|328)(4:369|582|370|371))(1:129))(1:131)|130|132|133|(2:135|137)|138|(0)(0))(1:(17:87|(1:89)(1:90)|91|(0)(0)|103|(0)(0)|117|(0)(0)|123|124|(0)(0)|130|132|133|(0)|138|(0)(0))(17:92|(1:94)(0)|98|(0)(0)|103|(0)(0)|117|(0)(0)|123|124|(0)(0)|130|132|133|(0)|138|(0)(0)))|503|377|623)|66|67|(0)(0)|71|(2:73|76)(0)|77|78|586|79|(0)(0)|83|84|521|(0)(0)|503|377|623) */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x05c8, code lost:
    
        r7.releaseOutputBuffer(r12, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x091f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02ce, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02cf, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02de A[Catch: all -> 0x02ce, TRY_LEAVE, TryCatch #24 {all -> 0x02ce, blocks: (B:87:0x02b6, B:100:0x02de, B:120:0x035a, B:137:0x03fe, B:92:0x02c6), top: B:521:0x02b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02e5 A[Catch: all -> 0x091f, TRY_ENTER, TryCatch #69 {all -> 0x091f, blocks: (B:79:0x028e, B:83:0x02a8, B:103:0x02eb, B:124:0x0375, B:132:0x03dd, B:138:0x0404, B:129:0x03d0, B:130:0x03d6, B:131:0x03d9, B:114:0x031f, B:116:0x0328, B:102:0x02e5), top: B:586:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0328 A[Catch: all -> 0x091f, TRY_LEAVE, TryCatch #69 {all -> 0x091f, blocks: (B:79:0x028e, B:83:0x02a8, B:103:0x02eb, B:124:0x0375, B:132:0x03dd, B:138:0x0404, B:129:0x03d0, B:130:0x03d6, B:131:0x03d9, B:114:0x031f, B:116:0x0328, B:102:0x02e5), top: B:586:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0040 A[Catch: all -> 0x0ad0, TRY_ENTER, TryCatch #25 {all -> 0x0ad0, blocks: (B:3:0x001e, B:14:0x0070, B:11:0x0040), top: B:523:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03d9 A[Catch: all -> 0x091f, TryCatch #69 {all -> 0x091f, blocks: (B:79:0x028e, B:83:0x02a8, B:103:0x02eb, B:124:0x0375, B:132:0x03dd, B:138:0x0404, B:129:0x03d0, B:130:0x03d6, B:131:0x03d9, B:114:0x031f, B:116:0x0328, B:102:0x02e5), top: B:586:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0435 A[Catch: all -> 0x0930, IOException -> 0x0939, IllegalStateException -> 0x093b, TRY_ENTER, TRY_LEAVE, TryCatch #64 {IOException -> 0x0939, IllegalStateException -> 0x093b, all -> 0x0930, blocks: (B:67:0x0250, B:71:0x025e, B:77:0x0282, B:140:0x0435, B:173:0x04d1, B:250:0x06b2, B:252:0x06cc, B:255:0x06e8, B:257:0x0715, B:274:0x074c, B:306:0x07f4, B:308:0x0802, B:310:0x081c, B:312:0x0824, B:316:0x0831, B:318:0x0835, B:321:0x0844, B:323:0x0874, B:325:0x0878, B:320:0x083e, B:265:0x0723, B:264:0x0720, B:272:0x072e, B:271:0x072b, B:273:0x072f, B:70:0x0256, B:65:0x0247), top: B:595:0x0247 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x069a A[Catch: all -> 0x069e, TRY_ENTER, TRY_LEAVE, TryCatch #67 {all -> 0x069e, blocks: (B:203:0x05ce, B:204:0x05d1, B:244:0x069a), top: B:554:0x0504 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x06cc A[Catch: all -> 0x0930, IOException -> 0x0939, IllegalStateException -> 0x093b, TRY_LEAVE, TryCatch #64 {IOException -> 0x0939, IllegalStateException -> 0x093b, all -> 0x0930, blocks: (B:67:0x0250, B:71:0x025e, B:77:0x0282, B:140:0x0435, B:173:0x04d1, B:250:0x06b2, B:252:0x06cc, B:255:0x06e8, B:257:0x0715, B:274:0x074c, B:306:0x07f4, B:308:0x0802, B:310:0x081c, B:312:0x0824, B:316:0x0831, B:318:0x0835, B:321:0x0844, B:323:0x0874, B:325:0x0878, B:320:0x083e, B:265:0x0723, B:264:0x0720, B:272:0x072e, B:271:0x072b, B:273:0x072f, B:70:0x0256, B:65:0x0247), top: B:595:0x0247 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x072f A[Catch: all -> 0x0930, IOException -> 0x0939, IllegalStateException -> 0x093b, TryCatch #64 {IOException -> 0x0939, IllegalStateException -> 0x093b, all -> 0x0930, blocks: (B:67:0x0250, B:71:0x025e, B:77:0x0282, B:140:0x0435, B:173:0x04d1, B:250:0x06b2, B:252:0x06cc, B:255:0x06e8, B:257:0x0715, B:274:0x074c, B:306:0x07f4, B:308:0x0802, B:310:0x081c, B:312:0x0824, B:316:0x0831, B:318:0x0835, B:321:0x0844, B:323:0x0874, B:325:0x0878, B:320:0x083e, B:265:0x0723, B:264:0x0720, B:272:0x072e, B:271:0x072b, B:273:0x072f, B:70:0x0256, B:65:0x0247), top: B:595:0x0247 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x081c A[Catch: all -> 0x0930, IOException -> 0x0939, IllegalStateException -> 0x093b, TryCatch #64 {IOException -> 0x0939, IllegalStateException -> 0x093b, all -> 0x0930, blocks: (B:67:0x0250, B:71:0x025e, B:77:0x0282, B:140:0x0435, B:173:0x04d1, B:250:0x06b2, B:252:0x06cc, B:255:0x06e8, B:257:0x0715, B:274:0x074c, B:306:0x07f4, B:308:0x0802, B:310:0x081c, B:312:0x0824, B:316:0x0831, B:318:0x0835, B:321:0x0844, B:323:0x0874, B:325:0x0878, B:320:0x083e, B:265:0x0723, B:264:0x0720, B:272:0x072e, B:271:0x072b, B:273:0x072f, B:70:0x0256, B:65:0x0247), top: B:595:0x0247 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0835 A[Catch: all -> 0x0930, IOException -> 0x0939, IllegalStateException -> 0x093b, TryCatch #64 {IOException -> 0x0939, IllegalStateException -> 0x093b, all -> 0x0930, blocks: (B:67:0x0250, B:71:0x025e, B:77:0x0282, B:140:0x0435, B:173:0x04d1, B:250:0x06b2, B:252:0x06cc, B:255:0x06e8, B:257:0x0715, B:274:0x074c, B:306:0x07f4, B:308:0x0802, B:310:0x081c, B:312:0x0824, B:316:0x0831, B:318:0x0835, B:321:0x0844, B:323:0x0874, B:325:0x0878, B:320:0x083e, B:265:0x0723, B:264:0x0720, B:272:0x072e, B:271:0x072b, B:273:0x072f, B:70:0x0256, B:65:0x0247), top: B:595:0x0247 }] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x083c  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0874 A[Catch: all -> 0x0930, IOException -> 0x0939, IllegalStateException -> 0x093b, TryCatch #64 {IOException -> 0x0939, IllegalStateException -> 0x093b, all -> 0x0930, blocks: (B:67:0x0250, B:71:0x025e, B:77:0x0282, B:140:0x0435, B:173:0x04d1, B:250:0x06b2, B:252:0x06cc, B:255:0x06e8, B:257:0x0715, B:274:0x074c, B:306:0x07f4, B:308:0x0802, B:310:0x081c, B:312:0x0824, B:316:0x0831, B:318:0x0835, B:321:0x0844, B:323:0x0874, B:325:0x0878, B:320:0x083e, B:265:0x0723, B:264:0x0720, B:272:0x072e, B:271:0x072b, B:273:0x072f, B:70:0x0256, B:65:0x0247), top: B:595:0x0247 }] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x090f  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x09c1  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0a4c A[Catch: all -> 0x0a6e, TryCatch #49 {all -> 0x0a6e, blocks: (B:335:0x08c4, B:334:0x08c1, B:472:0x0a42, B:474:0x0a4c, B:475:0x0a4f, B:477:0x0a53, B:478:0x0a66, B:479:0x0a6d, B:342:0x08d5, B:341:0x08d2, B:361:0x08fd, B:360:0x08fa, B:368:0x090e, B:367:0x090b, B:381:0x092f, B:380:0x092c, B:388:0x0944, B:389:0x0974, B:408:0x09a8, B:407:0x09a5, B:443:0x09f8, B:442:0x09f5, B:444:0x09f9, B:445:0x0a0e, B:452:0x0a1e, B:451:0x0a1b, B:459:0x0a2e, B:458:0x0a2b), top: B:556:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0a53 A[Catch: all -> 0x0a6e, TryCatch #49 {all -> 0x0a6e, blocks: (B:335:0x08c4, B:334:0x08c1, B:472:0x0a42, B:474:0x0a4c, B:475:0x0a4f, B:477:0x0a53, B:478:0x0a66, B:479:0x0a6d, B:342:0x08d5, B:341:0x08d2, B:361:0x08fd, B:360:0x08fa, B:368:0x090e, B:367:0x090b, B:381:0x092f, B:380:0x092c, B:388:0x0944, B:389:0x0974, B:408:0x09a8, B:407:0x09a5, B:443:0x09f8, B:442:0x09f5, B:444:0x09f9, B:445:0x0a0e, B:452:0x0a1e, B:451:0x0a1b, B:459:0x0a2e, B:458:0x0a2b), top: B:556:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:550:0x08dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0767 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0256 A[Catch: all -> 0x0930, IOException -> 0x0939, IllegalStateException -> 0x093b, TryCatch #64 {IOException -> 0x0939, IllegalStateException -> 0x093b, all -> 0x0930, blocks: (B:67:0x0250, B:71:0x025e, B:77:0x0282, B:140:0x0435, B:173:0x04d1, B:250:0x06b2, B:252:0x06cc, B:255:0x06e8, B:257:0x0715, B:274:0x074c, B:306:0x07f4, B:308:0x0802, B:310:0x081c, B:312:0x0824, B:316:0x0831, B:318:0x0835, B:321:0x0844, B:323:0x0874, B:325:0x0878, B:320:0x083e, B:265:0x0723, B:264:0x0720, B:272:0x072e, B:271:0x072b, B:273:0x072f, B:70:0x0256, B:65:0x0247), top: B:595:0x0247 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02d8  */
    /* JADX WARN: Type inference failed for: r26v28 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v5, types: [eieu] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(final cqwt cqwtVar) throws Throwable {
        eieu eieuVar;
        Throwable th;
        eieu eieuVar2;
        Throwable th2;
        int i;
        long j;
        Throwable th3;
        String str;
        Throwable th4;
        int i2;
        int iMax;
        int i3;
        boolean z;
        double d;
        double dSqrt;
        double d2;
        int iMax2;
        double d3;
        double d4;
        int i4;
        cqwm cqwmVar;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        Throwable th5;
        Throwable th6;
        eieu eieuVar3;
        MediaCodec mediaCodec;
        cqwp cqwpVar;
        String str2;
        int i5;
        String str3;
        MediaCodec mediaCodec2;
        MediaFormat mediaFormatCreateAudioFormat;
        eieu eieuVar4;
        Throwable th7;
        boolean z2;
        final cqxn cqxnVar;
        final cqwp cqwpVar2;
        eieu eieuVar5;
        int integer;
        double d5;
        String str4 = "VideoTranscoder.transcode";
        String str5 = "VideoTranscoder#logStats";
        String str6 = "createAudioOutputFormat";
        eieu eieuVarK = eiiy.k("VideoTranscoder#transcode");
        try {
            this.v = ((dzuc) this.x.b()).d();
            this.k = 0L;
        } catch (Throwable th8) {
            th = th8;
            eieuVar = eieuVarK;
        }
        try {
            if (this.q != null) {
                try {
                    if (this.r == null) {
                        this.q = (MediaCodecInfo) ((Optional) cohd.a("VideoTranscoder#selectVideoEncoder", new Supplier() { // from class: cqxb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return cqxk.a("video/avc");
                            }
                        })).orElse(null);
                        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) ((Optional) cohd.a("VideoTranscoder#selectAudioEncoder", new Supplier() { // from class: cqxe
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return cqxk.a("audio/mp4a-latm");
                            }
                        })).orElse(null);
                        this.r = mediaCodecInfo;
                        if (this.q == null || mediaCodecInfo == null) {
                            cqxn cqxnVar2 = this.m;
                            cqxnVar2.q(2);
                            cqxnVar2.r(2);
                            cqxnVar2.b();
                            throw new cqxm("Codecs not found " + String.valueOf(this.r) + " " + String.valueOf(this.q));
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    eieuVar = eieuVarK;
                    try {
                        eieuVar.close();
                        throw th;
                    } catch (Throwable th10) {
                        th.addSuppressed(th10);
                        throw th;
                    }
                }
            }
            try {
                this.m.p(2);
                try {
                    try {
                        eieu eieuVarK2 = eiiy.k("VideoTranscoder#createMuxer");
                        try {
                            this.i = g(((cqwk) cqwtVar).b);
                            eieuVarK2.close();
                            eieu eieuVarK3 = eiiy.k("VideoTranscoder#createExtractor");
                            try {
                                Uri uri = ((cqwk) cqwtVar).a;
                                this.a = f(uri);
                                this.b = f(uri);
                                eieuVarK3.close();
                                this.u = ((Integer) cohd.a("VideoTranscoder#extractVideoRotation", new Supplier() { // from class: cqxf
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        ejvr ejvrVar = new ejvr() { // from class: cqwx
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return Integer.valueOf(cqwv.a((cqwn) obj));
                                            }
                                        };
                                        Integer num = (Integer) cqwn.c(this.a.l, ((cqwk) cqwtVar).a, ejvrVar, 0);
                                        num.intValue();
                                        return num;
                                    }
                                })).intValue();
                                this.s = (MediaFormat) ((Optional) cohd.a("VideoTranscoder#selectAudioTrack", new Supplier() { // from class: cqxg
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        MediaExtractor mediaExtractor = this.a.b;
                                        for (int i6 = 0; i6 < mediaExtractor.getTrackCount(); i6++) {
                                            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i6);
                                            ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "selectAudioTrack", 839, "VideoTranscoder.java")).w("format for track %s is %s", i6, trackFormat);
                                            String string = trackFormat.getString("mime");
                                            if (string != null && (string.startsWith("audio/") || ejuf.e(string, "application/ogg"))) {
                                                mediaExtractor.selectTrack(i6);
                                                return Optional.of(trackFormat);
                                            }
                                        }
                                        return Optional.empty();
                                    }
                                })).orElse(null);
                                MediaFormat mediaFormat = (MediaFormat) ((Optional) cohd.a("VideoTranscoder#selectVideoTrack", new Supplier() { // from class: cqxh
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        MediaExtractor mediaExtractor = this.a.a;
                                        for (int i6 = 0; i6 < mediaExtractor.getTrackCount(); i6++) {
                                            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i6);
                                            ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "selectVideoTrack", 852, "VideoTranscoder.java")).w("format for track %s is %s", i6, trackFormat);
                                            String string = trackFormat.getString("mime");
                                            if (string != null && string.startsWith("video/")) {
                                                mediaExtractor.selectTrack(i6);
                                                return Optional.of(trackFormat);
                                            }
                                        }
                                        return Optional.empty();
                                    }
                                })).orElse(null);
                                this.t = mediaFormat;
                                if (mediaFormat == null) {
                                    cqxn cqxnVar3 = this.m;
                                    cqxnVar3.q(5);
                                    cqxnVar3.r(5);
                                    throw new cqxm("Video track not found");
                                }
                                eieu eieuVarK4 = eiiy.k("VideoTranscoder#getFrameRate");
                                try {
                                    MediaExtractor mediaExtractor = this.a;
                                    try {
                                        long sampleTime = mediaExtractor.getSampleTime();
                                        int iJ = j(mediaExtractor);
                                        long sampleTime2 = mediaExtractor.getSampleTime();
                                        if (iJ == 5) {
                                            try {
                                                iJ = j(mediaExtractor);
                                                if (iJ == 5) {
                                                    sampleTime2 = mediaExtractor.getSampleTime();
                                                    sampleTime = sampleTime2;
                                                    eieuVar2 = eieuVarK4;
                                                    if (iJ != 5) {
                                                        try {
                                                            this.m.r(7);
                                                            throw new cqxm("Could not determine frame rate. Not enough frames.");
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            j = 0;
                                                            i = 0;
                                                            mediaExtractor.seekTo(j, i);
                                                            throw th;
                                                        }
                                                    }
                                                    try {
                                                        double d6 = n;
                                                        long j2 = sampleTime2 - sampleTime;
                                                        double d7 = (5.0d * d6) / j2;
                                                        try {
                                                            int iRound = (int) Math.round(d7);
                                                            ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "getFrameRate", 781, "VideoTranscoder.java")).L("getFrameRate: sampleStartTime=%d, sampleEndTime=%d, delta=%d, frameCount=%d, framerate=%d (%.3f)", Long.valueOf(sampleTime), Long.valueOf(sampleTime2), Long.valueOf(j2), 5, Integer.valueOf(iRound), Double.valueOf(d7));
                                                            try {
                                                                mediaExtractor.seekTo(0L, 0);
                                                                try {
                                                                    eieuVar2.close();
                                                                    eieu eieuVarK5 = eiiy.k("VideoTranscoder#getDuration");
                                                                    try {
                                                                        MediaExtractor mediaExtractor2 = this.a;
                                                                        mediaExtractor2.seekTo(0L, 0);
                                                                        long j3 = 0;
                                                                        while (mediaExtractor2.advance()) {
                                                                            try {
                                                                                long sampleTime3 = mediaExtractor2.getSampleTime();
                                                                                if (sampleTime3 > 0) {
                                                                                    j3 = sampleTime3;
                                                                                }
                                                                            } catch (Throwable th12) {
                                                                                th3 = th12;
                                                                                try {
                                                                                    eieuVarK5.close();
                                                                                    throw th3;
                                                                                } catch (Throwable th13) {
                                                                                    th3.addSuppressed(th13);
                                                                                    throw th3;
                                                                                }
                                                                            }
                                                                        }
                                                                        mediaExtractor2.seekTo(0L, 0);
                                                                        long j4 = j3;
                                                                        if (j4 <= 0) {
                                                                            try {
                                                                                this.m.r(8);
                                                                                throw new cqxm("Could not determine video duration");
                                                                            } catch (Throwable th14) {
                                                                                th = th14;
                                                                                th3 = th;
                                                                                eieuVarK5.close();
                                                                                throw th3;
                                                                            }
                                                                        }
                                                                        double d8 = j4 / d6;
                                                                        eieuVarK5.close();
                                                                        cqxn cqxnVar4 = this.m;
                                                                        try {
                                                                            cqxnVar4.f(Duration.ofSeconds((long) d8));
                                                                            cohd.b("VideoTranscoder#setInputSize", new Runnable() { // from class: cqxi
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0063 -> B:31:0x0081). Please report as a decompilation issue!!! */
                                                                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0065 -> B:31:0x0081). Please report as a decompilation issue!!! */
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() throws IOException {
                                                                                    ekrw ekrwVarJ;
                                                                                    Uri uri2 = ((cqwk) cqwtVar).a;
                                                                                    int i6 = cqxo.b;
                                                                                    cqxk cqxkVar = this.a;
                                                                                    AssetFileDescriptor assetFileDescriptorD = null;
                                                                                    long length = 0;
                                                                                    try {
                                                                                        try {
                                                                                            assetFileDescriptorD = ebsv.d(cqxkVar.l, uri2);
                                                                                            if (assetFileDescriptorD == null) {
                                                                                                ((eksl) ((eksl) cqxo.a.j()).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoderUtil", "getContentLengthForLogging", 48, "VideoTranscoderUtil.java")).t("Cannot open asset of %s for file size logging", uri2);
                                                                                            } else {
                                                                                                length = assetFileDescriptorD.getLength();
                                                                                                try {
                                                                                                    assetFileDescriptorD.close();
                                                                                                } catch (IOException e) {
                                                                                                    e = e;
                                                                                                    ekrwVarJ = cqxo.a.j();
                                                                                                    ((eksl) ((eksl) ((eksl) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoderUtil", "getContentLengthForLogging", 61, "VideoTranscoderUtil.java")).t("Cannot close AssetFileDescriptor for %s during file size logging", uri2);
                                                                                                    cqxkVar.m.g((int) length);
                                                                                                }
                                                                                            }
                                                                                        } catch (FileNotFoundException e2) {
                                                                                            ((eksl) ((eksl) ((eksl) cqxo.a.j()).g(e2)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoderUtil", "getContentLengthForLogging", 54, "VideoTranscoderUtil.java")).t("Cannot query file size of %s for logging", uri2);
                                                                                            if (assetFileDescriptorD != null) {
                                                                                                try {
                                                                                                    assetFileDescriptorD.close();
                                                                                                } catch (IOException e3) {
                                                                                                    e = e3;
                                                                                                    ekrwVarJ = cqxo.a.j();
                                                                                                    ((eksl) ((eksl) ((eksl) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoderUtil", "getContentLengthForLogging", 61, "VideoTranscoderUtil.java")).t("Cannot close AssetFileDescriptor for %s during file size logging", uri2);
                                                                                                    cqxkVar.m.g((int) length);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        cqxkVar.m.g((int) length);
                                                                                    } catch (Throwable th15) {
                                                                                        if (assetFileDescriptorD != null) {
                                                                                            try {
                                                                                                assetFileDescriptorD.close();
                                                                                            } catch (IOException e4) {
                                                                                                ((eksl) ((eksl) ((eksl) cqxo.a.j()).g(e4)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoderUtil", "getContentLengthForLogging", 61, "VideoTranscoderUtil.java")).t("Cannot close AssetFileDescriptor for %s during file size logging", uri2);
                                                                                            }
                                                                                        }
                                                                                        throw th15;
                                                                                    }
                                                                                }
                                                                            });
                                                                            long j5 = ((cqwk) cqwtVar).c;
                                                                            cqxnVar4.j((int) j5);
                                                                            eksp ekspVar = cqxo.a;
                                                                            eksl ekslVar = (eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "transcodeInTrace", 242, "VideoTranscoder.java");
                                                                            Integer numValueOf = Integer.valueOf(iRound);
                                                                            Double dValueOf = Double.valueOf(d8);
                                                                            Long lValueOf = Long.valueOf(j5);
                                                                            ekslVar.I("frameRate=%s, duration=%s, fileSizeLimit=%s", numValueOf, dValueOf, lValueOf);
                                                                            double d9 = ((cqwk) cqwtVar).d;
                                                                            int i6 = (int) (((8 * j5) / d8) * d9);
                                                                            if (i6 <= 32768) {
                                                                                ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "transcodeInTrace", 250, "VideoTranscoder.java")).J("sizeLimit: %s, duration: %s, framerate: %s, limit: %s", lValueOf, dValueOf, numValueOf, Integer.valueOf(i6));
                                                                                cqxnVar4.q(3);
                                                                                cqxnVar4.r(3);
                                                                                throw new cqwl(null);
                                                                            }
                                                                            double d10 = ((cqwk) cqwtVar).f;
                                                                            this.p = d10;
                                                                            boolean zB = eolk.b(d10, 0.0d, 1.0E-6d);
                                                                            try {
                                                                                if (!zB) {
                                                                                    if (eolk.b(d9, 1.0d, 1.0E-6d)) {
                                                                                        str = "VideoTranscoder#logStats";
                                                                                        try {
                                                                                            this.o = Math.min((i6 / iRound) / 140000.0d, 0.3d);
                                                                                        } catch (IOException e) {
                                                                                            e = e;
                                                                                            cqxn cqxnVar5 = this.m;
                                                                                            cqxnVar5.q(4);
                                                                                            if (!(e instanceof cqxm)) {
                                                                                                cqxnVar5.r(4);
                                                                                            }
                                                                                            if (e instanceof IOException) {
                                                                                                this.a = null;
                                                                                                this.b = null;
                                                                                                this.e = null;
                                                                                                this.d = null;
                                                                                                this.g = null;
                                                                                                this.f = null;
                                                                                                this.h = null;
                                                                                                this.i = null;
                                                                                                this.c = null;
                                                                                            }
                                                                                            throw new cqxm("MediaCodec failed", e);
                                                                                        } catch (IllegalStateException e2) {
                                                                                            e = e2;
                                                                                            cqxn cqxnVar52 = this.m;
                                                                                            cqxnVar52.q(4);
                                                                                            if (!(e instanceof cqxm)) {
                                                                                            }
                                                                                            if (e instanceof IOException) {
                                                                                            }
                                                                                            throw new cqxm("MediaCodec failed", e);
                                                                                        } catch (Throwable th15) {
                                                                                            th = th15;
                                                                                            str6 = "VideoTranscoder.transcode";
                                                                                            str5 = "VideoTranscoder#release";
                                                                                            str4 = str;
                                                                                            final cqxn cqxnVar6 = this.m;
                                                                                            cqxnVar6.getClass();
                                                                                            cohd.b(str4, new Runnable() { // from class: cqxc
                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                @Override // java.lang.Runnable
                                                                                                public final void run() {
                                                                                                    cqxnVar6.b();
                                                                                                }
                                                                                            });
                                                                                            cohd.b(str5, new Runnable() { // from class: cqxd
                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                @Override // java.lang.Runnable
                                                                                                public final void run() {
                                                                                                    cqxk cqxkVar = this.a;
                                                                                                    cqxk.c(cqxkVar.a);
                                                                                                    cqxk.c(cqxkVar.b);
                                                                                                    cqxk.b(cqxkVar.e);
                                                                                                    cqwq cqwqVar = cqxkVar.d;
                                                                                                    if (cqwqVar != null) {
                                                                                                        cqwqVar.c.release();
                                                                                                    }
                                                                                                    cqxk.b(cqxkVar.g);
                                                                                                    cqxk.b(cqxkVar.f);
                                                                                                    cqxk.b(cqxkVar.h);
                                                                                                    MediaMuxer mediaMuxer = cqxkVar.i;
                                                                                                    if (mediaMuxer != null) {
                                                                                                        try {
                                                                                                            mediaMuxer.release();
                                                                                                        } catch (IllegalStateException e3) {
                                                                                                            ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e3)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "release", (char) 912, "VideoTranscoder.java")).q("Error releasing muxer");
                                                                                                        }
                                                                                                    }
                                                                                                    cqwm cqwmVar2 = cqxkVar.c;
                                                                                                    if (cqwmVar2 != null) {
                                                                                                        if (cqwmVar2.c != EGL14.EGL_NO_SURFACE) {
                                                                                                            EGL14.eglDestroySurface(cqwmVar2.a, cqwmVar2.c);
                                                                                                            EGL14.eglDestroyContext(cqwmVar2.a, cqwmVar2.b);
                                                                                                            EGL14.eglReleaseThread();
                                                                                                            EGL14.eglTerminate(cqwmVar2.a);
                                                                                                        }
                                                                                                        Surface surface = cqwmVar2.d;
                                                                                                        if (surface != null) {
                                                                                                            surface.release();
                                                                                                        }
                                                                                                        cqwmVar2.a = EGL14.EGL_NO_DISPLAY;
                                                                                                        cqwmVar2.b = EGL14.EGL_NO_CONTEXT;
                                                                                                        cqwmVar2.c = EGL14.EGL_NO_SURFACE;
                                                                                                        cqwmVar2.d = null;
                                                                                                    }
                                                                                                }
                                                                                            });
                                                                                            ((dzuc) this.x.b()).f(this.v, new dzfh(str6), null, dzua.SUCCESS);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    int iMin = this.s != null ? 0 : Math.min(131072, i6 >> 3);
                                                                                    int i7 = i6 - iMin;
                                                                                    ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "transcodeInTrace", 274, "VideoTranscoder.java")).u("a/v bitrate=%s/%s", iMin, i7);
                                                                                    ?? r26 = 5242880;
                                                                                    boolean z3 = !((cqwk) cqwtVar).e && j5 >= 5242880;
                                                                                    MediaFormat mediaFormat2 = this.t;
                                                                                    int i8 = this.u;
                                                                                    eieu eieuVarK6 = eiiy.k("VideoTranscoder#configureAndStartVideoEncoder");
                                                                                    boolean z4 = z3;
                                                                                    int iE = e(mediaFormat2, "width");
                                                                                    int iE2 = e(mediaFormat2, "height");
                                                                                    int i9 = i(mediaFormat2);
                                                                                    i2 = i9 == 0 ? i9 : i8;
                                                                                    cqxnVar4.o(iE);
                                                                                    cqxnVar4.m(iE2);
                                                                                    if (i2 == 0) {
                                                                                        iMax = iE2;
                                                                                        i3 = iE;
                                                                                        z = false;
                                                                                        if (z) {
                                                                                            cqxnVar4.m(i3);
                                                                                            cqxnVar4.o(iMax);
                                                                                        } else {
                                                                                            cqxnVar4.m(iMax);
                                                                                            cqxnVar4.o(i3);
                                                                                        }
                                                                                        cqxnVar4.n(mediaFormat2.getString("mime"));
                                                                                        cqxnVar4.l(iRound);
                                                                                        double d11 = i3;
                                                                                        int i10 = i3;
                                                                                        double d12 = iMax;
                                                                                        double d13 = d11 / d12;
                                                                                        if (!z4) {
                                                                                            d = d12;
                                                                                            int i11 = (int) (i7 / (iRound * this.o));
                                                                                            ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "getOutputVideoMaxHeight", 708, "VideoTranscoder.java")).r("pixelBudget=%s", i11);
                                                                                            dSqrt = Math.sqrt(i11 / d13);
                                                                                        } else if (i7 <= 2000000) {
                                                                                            d5 = 360.0d;
                                                                                            if (d13 <= 1.0d) {
                                                                                                d5 /= d13;
                                                                                            }
                                                                                            double d14 = d5;
                                                                                            d = d12;
                                                                                            dSqrt = d14;
                                                                                        } else if (d13 > 1.0d) {
                                                                                            d5 = 480.0d;
                                                                                            double d142 = d5;
                                                                                            d = d12;
                                                                                            dSqrt = d142;
                                                                                        } else {
                                                                                            d5 = 480.0d;
                                                                                            d5 /= d13;
                                                                                            double d1422 = d5;
                                                                                            d = d12;
                                                                                            dSqrt = d1422;
                                                                                        }
                                                                                        if (dSqrt < d) {
                                                                                            iMax = Math.max(132, ((int) dSqrt) & (-4));
                                                                                            d2 = dSqrt;
                                                                                            iMax2 = Math.max(132, ((int) (iMax * d13)) & (-4));
                                                                                        } else {
                                                                                            d2 = dSqrt;
                                                                                            iMax2 = i10;
                                                                                        }
                                                                                        double d15 = iMax2 / iMax;
                                                                                        ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createVideoOutputFormat", 669, "VideoTranscoder.java")).J("inputWidth=%s, inputHeight=%s, width=%s, height=%s", Integer.valueOf(iE), Integer.valueOf(iE2), Integer.valueOf(iMax2), Integer.valueOf(iMax));
                                                                                        ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createVideoOutputFormat", 672, "VideoTranscoder.java")).I("aspect=%s, outputAspect=%s, maxHeight=%s", Double.valueOf(d13), Double.valueOf(d15), Double.valueOf(d2));
                                                                                        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", iMax2, iMax);
                                                                                        if (!z4) {
                                                                                            d3 = i7;
                                                                                            d4 = this.p;
                                                                                        } else if (i7 > 2000000) {
                                                                                            i4 = 1960000;
                                                                                            mediaFormatCreateVideoFormat.setInteger("bitrate", i4);
                                                                                            mediaFormatCreateVideoFormat.setInteger("frame-rate", iRound);
                                                                                            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 100);
                                                                                            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                                                                                            if (Build.VERSION.SDK_INT >= 31 && j5 < 5242880) {
                                                                                                mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 2);
                                                                                            }
                                                                                            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(this.q.getName());
                                                                                            this.g = mediaCodecCreateByCodecName;
                                                                                            mediaCodecCreateByCodecName.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                                                                                            this.c = new cqwm(this.g.createInputSurface());
                                                                                            this.g.start();
                                                                                            cqwmVar = this.c;
                                                                                            eGLDisplay = cqwmVar.a;
                                                                                            eGLSurface = cqwmVar.c;
                                                                                            if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, cqwmVar.b)) {
                                                                                                try {
                                                                                                    throw new RuntimeException("eglMakeCurrent failed");
                                                                                                } catch (Throwable th16) {
                                                                                                    th = th16;
                                                                                                    th4 = th;
                                                                                                    eieuVarK6.close();
                                                                                                    throw th4;
                                                                                                }
                                                                                            }
                                                                                            eieuVarK6.close();
                                                                                            eieu eieuVarK7 = eiiy.k("VideoTranscoder#configureAndStartVideoDecoder");
                                                                                            try {
                                                                                                int iE3 = e(mediaFormat2, "width");
                                                                                                int iE4 = e(mediaFormat2, "height");
                                                                                                if (i(mediaFormat2) % 180 == 90) {
                                                                                                    try {
                                                                                                        this.d = cqwq.a(iE4, iE3, zB);
                                                                                                    } catch (Throwable th17) {
                                                                                                        th5 = th17;
                                                                                                        try {
                                                                                                            eieuVarK7.close();
                                                                                                            throw th5;
                                                                                                        } catch (Throwable th18) {
                                                                                                            th5.addSuppressed(th18);
                                                                                                            throw th5;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    this.d = cqwq.a(iE3, iE4, zB);
                                                                                                }
                                                                                                boolean z5 = Build.VERSION.SDK_INT >= 31 && ((integer = mediaFormat2.getInteger("color-transfer", -1)) == 7 || integer == 6);
                                                                                                if (z5) {
                                                                                                    mediaFormat2.setInteger("color-transfer-request", 3);
                                                                                                }
                                                                                                String str7 = "mime";
                                                                                                this.e = MediaCodec.createDecoderByType(mediaFormat2.getString(str7));
                                                                                                cqwq cqwqVar = this.d;
                                                                                                this.e.configure(mediaFormat2, cqwqVar == null ? null : cqwqVar.c, (MediaCrypto) null, 0);
                                                                                                if (z5 && this.e.getInputFormat().getInteger("color-transfer-request", -1) != 3) {
                                                                                                    ((eksl) ((eksl) ekspVar.j()).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createVideoPipeline", 600, "VideoTranscoder.java")).q("Sdr tone mapping is not supported!");
                                                                                                }
                                                                                                this.e.start();
                                                                                                eieuVarK7.close();
                                                                                                cqwp cqwpVar3 = new cqwp(this.a, this.e, this.g, this.c, this.d);
                                                                                                MediaFormat mediaFormat3 = this.s;
                                                                                                eieu eieuVarK8 = eiiy.k("VideoTranscoder#createAudioOutputFormat");
                                                                                                try {
                                                                                                    if (mediaFormat3 == null) {
                                                                                                        cqwpVar = cqwpVar3;
                                                                                                        str2 = str7;
                                                                                                        i5 = iMin;
                                                                                                        eieuVar5 = eieuVarK8;
                                                                                                    } else {
                                                                                                        try {
                                                                                                            try {
                                                                                                                int integer2 = mediaFormat3.getInteger("sample-rate");
                                                                                                                int integer3 = mediaFormat3.getInteger("channel-count");
                                                                                                                String string = mediaFormat3.getString(str7);
                                                                                                                try {
                                                                                                                    MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string);
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            eksp ekspVar2 = cqxo.a;
                                                                                                                            str3 = "createAudioOutputFormat";
                                                                                                                            try {
                                                                                                                                ((eksl) ekspVar2.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", str3, 482, "VideoTranscoder.java")).t("createAudioOutputFormat: inputFormat %s", mediaFormat3);
                                                                                                                                mediaCodecCreateDecoderByType.configure(mediaFormat3, (Surface) null, (MediaCrypto) null, 0);
                                                                                                                                mediaCodecCreateDecoderByType.start();
                                                                                                                                ByteBuffer[] inputBuffers = mediaCodecCreateDecoderByType.getInputBuffers();
                                                                                                                                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                                                                                                                while (true) {
                                                                                                                                    int iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(10000L);
                                                                                                                                    if (iDequeueInputBuffer != -1) {
                                                                                                                                        eieuVar3 = eieuVarK8;
                                                                                                                                        try {
                                                                                                                                            mediaCodec2 = mediaCodecCreateDecoderByType;
                                                                                                                                        } catch (IllegalStateException e3) {
                                                                                                                                            e = e3;
                                                                                                                                            cqwpVar = cqwpVar3;
                                                                                                                                            str2 = str7;
                                                                                                                                            i5 = iMin;
                                                                                                                                            eieuVar3 = eieuVar3;
                                                                                                                                            mediaCodec = mediaCodecCreateDecoderByType;
                                                                                                                                            ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", str3, 518, "VideoTranscoder.java")).q("Couldn't determine audio output format");
                                                                                                                                            if (mediaCodec != null) {
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                this.b.seekTo(0L, 0);
                                                                                                                                                eieuVar5 = eieuVar3;
                                                                                                                                                mediaFormatCreateAudioFormat = null;
                                                                                                                                                eieuVar4 = eieuVar5;
                                                                                                                                                eieuVar4.close();
                                                                                                                                                ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createAudioPipeline", 428, "VideoTranscoder.java")).D("containerInputFormat=%s, outputFormat=%s", mediaFormat3, mediaFormatCreateAudioFormat);
                                                                                                                                                if (mediaFormatCreateAudioFormat != null) {
                                                                                                                                                }
                                                                                                                                                final cqwp cqwpVar4 = new cqwp(this.b, this.f, this.h);
                                                                                                                                                long jA = this.w.a();
                                                                                                                                                eieu eieuVarK9 = eiiy.k("VideoTranscoder#transcoding");
                                                                                                                                                while (!this.j) {
                                                                                                                                                    try {
                                                                                                                                                    } catch (Throwable th19) {
                                                                                                                                                        th7 = th19;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                eieuVarK9.close();
                                                                                                                                                eieu eieuVarK10 = eiiy.k("VideoTranscoder#stopMuxer");
                                                                                                                                                this.i.stop();
                                                                                                                                                eieuVarK10.close();
                                                                                                                                                File file = ((cqwk) cqwtVar).b;
                                                                                                                                                this.k = file.length();
                                                                                                                                                long jA2 = this.w.a() - jA;
                                                                                                                                                if (!this.j) {
                                                                                                                                                }
                                                                                                                                                if (this.j) {
                                                                                                                                                }
                                                                                                                                                cqxnVar = this.m;
                                                                                                                                                cqxnVar.h((int) this.k);
                                                                                                                                                cqxnVar.k(Duration.ofMillis(jA2));
                                                                                                                                                ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "transcodeInTrace", 343, "VideoTranscoder.java")).I("Encoded to %s bytes into %s in %s ms", Long.valueOf(this.k), file, Long.valueOf(jA2));
                                                                                                                                                if (!z2) {
                                                                                                                                                }
                                                                                                                                                cqxnVar.getClass();
                                                                                                                                                cohd.b(str, new Runnable() { // from class: cqxc
                                                                                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                                                    @Override // java.lang.Runnable
                                                                                                                                                    public final void run() {
                                                                                                                                                        cqxnVar.b();
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                cohd.b("VideoTranscoder#release", new Runnable() { // from class: cqxd
                                                                                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                                                    @Override // java.lang.Runnable
                                                                                                                                                    public final void run() {
                                                                                                                                                        cqxk cqxkVar = this.a;
                                                                                                                                                        cqxk.c(cqxkVar.a);
                                                                                                                                                        cqxk.c(cqxkVar.b);
                                                                                                                                                        cqxk.b(cqxkVar.e);
                                                                                                                                                        cqwq cqwqVar2 = cqxkVar.d;
                                                                                                                                                        if (cqwqVar2 != null) {
                                                                                                                                                            cqwqVar2.c.release();
                                                                                                                                                        }
                                                                                                                                                        cqxk.b(cqxkVar.g);
                                                                                                                                                        cqxk.b(cqxkVar.f);
                                                                                                                                                        cqxk.b(cqxkVar.h);
                                                                                                                                                        MediaMuxer mediaMuxer = cqxkVar.i;
                                                                                                                                                        if (mediaMuxer != null) {
                                                                                                                                                            try {
                                                                                                                                                                mediaMuxer.release();
                                                                                                                                                            } catch (IllegalStateException e32) {
                                                                                                                                                                ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e32)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "release", (char) 912, "VideoTranscoder.java")).q("Error releasing muxer");
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        cqwm cqwmVar2 = cqxkVar.c;
                                                                                                                                                        if (cqwmVar2 != null) {
                                                                                                                                                            if (cqwmVar2.c != EGL14.EGL_NO_SURFACE) {
                                                                                                                                                                EGL14.eglDestroySurface(cqwmVar2.a, cqwmVar2.c);
                                                                                                                                                                EGL14.eglDestroyContext(cqwmVar2.a, cqwmVar2.b);
                                                                                                                                                                EGL14.eglReleaseThread();
                                                                                                                                                                EGL14.eglTerminate(cqwmVar2.a);
                                                                                                                                                            }
                                                                                                                                                            Surface surface = cqwmVar2.d;
                                                                                                                                                            if (surface != null) {
                                                                                                                                                                surface.release();
                                                                                                                                                            }
                                                                                                                                                            cqwmVar2.a = EGL14.EGL_NO_DISPLAY;
                                                                                                                                                            cqwmVar2.b = EGL14.EGL_NO_CONTEXT;
                                                                                                                                                            cqwmVar2.c = EGL14.EGL_NO_SURFACE;
                                                                                                                                                            cqwmVar2.d = null;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                ((dzuc) this.x.b()).f(this.v, new dzfh("VideoTranscoder.transcode"), null, dzua.SUCCESS);
                                                                                                                                                eieuVarK.close();
                                                                                                                                                return z2;
                                                                                                                                            } catch (Throwable th20) {
                                                                                                                                                th = th20;
                                                                                                                                                th6 = th;
                                                                                                                                                r26 = eieuVar3;
                                                                                                                                                try {
                                                                                                                                                    r26.close();
                                                                                                                                                    throw th6;
                                                                                                                                                } catch (Throwable th21) {
                                                                                                                                                    th6.addSuppressed(th21);
                                                                                                                                                    throw th6;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th22) {
                                                                                                                                            th = th22;
                                                                                                                                            mediaCodec = mediaCodecCreateDecoderByType;
                                                                                                                                            eieuVar3 = eieuVar3;
                                                                                                                                            if (mediaCodec != null) {
                                                                                                                                            }
                                                                                                                                            this.b.seekTo(0L, 0);
                                                                                                                                            throw th;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            int sampleData = this.b.readSampleData(inputBuffers[iDequeueInputBuffer], 0);
                                                                                                                                            long sampleTime4 = this.b.getSampleTime();
                                                                                                                                            int sampleFlags = this.b.getSampleFlags();
                                                                                                                                            ((eksl) ekspVar2.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", str3, 494, "VideoTranscoder.java")).J("queueInputBuffer: bufferIndex=%s, size=%s, time= %s, flags=%s", Integer.valueOf(iDequeueInputBuffer), Integer.valueOf(sampleData), Long.valueOf(sampleTime4), Integer.valueOf(sampleFlags));
                                                                                                                                            mediaCodec2.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, sampleTime4, sampleFlags);
                                                                                                                                            mediaCodec = mediaCodec2;
                                                                                                                                            if (sampleData == 0) {
                                                                                                                                                cqwpVar = cqwpVar3;
                                                                                                                                                str2 = str7;
                                                                                                                                                i5 = iMin;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
                                                                                                                                                    cqwpVar = cqwpVar3;
                                                                                                                                                    try {
                                                                                                                                                        i5 = iMin;
                                                                                                                                                        try {
                                                                                                                                                            str2 = str7;
                                                                                                                                                            try {
                                                                                                                                                                ((eksl) ekspVar2.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", str3, 503, "VideoTranscoder.java")).I("dequeueOutputBuffer: code=%s, flags=%s, size=%s", Integer.valueOf(iDequeueOutputBuffer), Integer.valueOf(bufferInfo.flags), Integer.valueOf(bufferInfo.size));
                                                                                                                                                                if (iDequeueOutputBuffer >= 0) {
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                                if (iDequeueOutputBuffer == -2) {
                                                                                                                                                                    MediaFormat outputFormat = mediaCodec.getOutputFormat();
                                                                                                                                                                    int integer4 = outputFormat.getInteger("sample-rate");
                                                                                                                                                                    integer3 = outputFormat.getInteger("channel-count");
                                                                                                                                                                    integer2 = integer4;
                                                                                                                                                                }
                                                                                                                                                            } catch (IllegalStateException e4) {
                                                                                                                                                                e = e4;
                                                                                                                                                                ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", str3, 518, "VideoTranscoder.java")).q("Couldn't determine audio output format");
                                                                                                                                                                if (mediaCodec != null) {
                                                                                                                                                                    mediaCodec.release();
                                                                                                                                                                }
                                                                                                                                                                this.b.seekTo(0L, 0);
                                                                                                                                                                eieuVar5 = eieuVar3;
                                                                                                                                                                mediaFormatCreateAudioFormat = null;
                                                                                                                                                                eieuVar4 = eieuVar5;
                                                                                                                                                                eieuVar4.close();
                                                                                                                                                                ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createAudioPipeline", 428, "VideoTranscoder.java")).D("containerInputFormat=%s, outputFormat=%s", mediaFormat3, mediaFormatCreateAudioFormat);
                                                                                                                                                                if (mediaFormatCreateAudioFormat != null) {
                                                                                                                                                                }
                                                                                                                                                                final cqwp cqwpVar42 = new cqwp(this.b, this.f, this.h);
                                                                                                                                                                long jA3 = this.w.a();
                                                                                                                                                                eieu eieuVarK92 = eiiy.k("VideoTranscoder#transcoding");
                                                                                                                                                                while (!this.j) {
                                                                                                                                                                }
                                                                                                                                                                eieuVarK92.close();
                                                                                                                                                                eieu eieuVarK102 = eiiy.k("VideoTranscoder#stopMuxer");
                                                                                                                                                                this.i.stop();
                                                                                                                                                                eieuVarK102.close();
                                                                                                                                                                File file2 = ((cqwk) cqwtVar).b;
                                                                                                                                                                this.k = file2.length();
                                                                                                                                                                long jA22 = this.w.a() - jA3;
                                                                                                                                                                if (!this.j) {
                                                                                                                                                                }
                                                                                                                                                                if (this.j) {
                                                                                                                                                                }
                                                                                                                                                                cqxnVar = this.m;
                                                                                                                                                                cqxnVar.h((int) this.k);
                                                                                                                                                                cqxnVar.k(Duration.ofMillis(jA22));
                                                                                                                                                                ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "transcodeInTrace", 343, "VideoTranscoder.java")).I("Encoded to %s bytes into %s in %s ms", Long.valueOf(this.k), file2, Long.valueOf(jA22));
                                                                                                                                                                if (!z2) {
                                                                                                                                                                }
                                                                                                                                                                cqxnVar.getClass();
                                                                                                                                                                cohd.b(str, new Runnable() { // from class: cqxc
                                                                                                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                                                                    @Override // java.lang.Runnable
                                                                                                                                                                    public final void run() {
                                                                                                                                                                        cqxnVar.b();
                                                                                                                                                                    }
                                                                                                                                                                });
                                                                                                                                                                cohd.b("VideoTranscoder#release", new Runnable() { // from class: cqxd
                                                                                                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                                                                    @Override // java.lang.Runnable
                                                                                                                                                                    public final void run() {
                                                                                                                                                                        cqxk cqxkVar = this.a;
                                                                                                                                                                        cqxk.c(cqxkVar.a);
                                                                                                                                                                        cqxk.c(cqxkVar.b);
                                                                                                                                                                        cqxk.b(cqxkVar.e);
                                                                                                                                                                        cqwq cqwqVar2 = cqxkVar.d;
                                                                                                                                                                        if (cqwqVar2 != null) {
                                                                                                                                                                            cqwqVar2.c.release();
                                                                                                                                                                        }
                                                                                                                                                                        cqxk.b(cqxkVar.g);
                                                                                                                                                                        cqxk.b(cqxkVar.f);
                                                                                                                                                                        cqxk.b(cqxkVar.h);
                                                                                                                                                                        MediaMuxer mediaMuxer = cqxkVar.i;
                                                                                                                                                                        if (mediaMuxer != null) {
                                                                                                                                                                            try {
                                                                                                                                                                                mediaMuxer.release();
                                                                                                                                                                            } catch (IllegalStateException e32) {
                                                                                                                                                                                ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e32)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "release", (char) 912, "VideoTranscoder.java")).q("Error releasing muxer");
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        cqwm cqwmVar2 = cqxkVar.c;
                                                                                                                                                                        if (cqwmVar2 != null) {
                                                                                                                                                                            if (cqwmVar2.c != EGL14.EGL_NO_SURFACE) {
                                                                                                                                                                                EGL14.eglDestroySurface(cqwmVar2.a, cqwmVar2.c);
                                                                                                                                                                                EGL14.eglDestroyContext(cqwmVar2.a, cqwmVar2.b);
                                                                                                                                                                                EGL14.eglReleaseThread();
                                                                                                                                                                                EGL14.eglTerminate(cqwmVar2.a);
                                                                                                                                                                            }
                                                                                                                                                                            Surface surface = cqwmVar2.d;
                                                                                                                                                                            if (surface != null) {
                                                                                                                                                                                surface.release();
                                                                                                                                                                            }
                                                                                                                                                                            cqwmVar2.a = EGL14.EGL_NO_DISPLAY;
                                                                                                                                                                            cqwmVar2.b = EGL14.EGL_NO_CONTEXT;
                                                                                                                                                                            cqwmVar2.c = EGL14.EGL_NO_SURFACE;
                                                                                                                                                                            cqwmVar2.d = null;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                });
                                                                                                                                                                ((dzuc) this.x.b()).f(this.v, new dzfh("VideoTranscoder.transcode"), null, dzua.SUCCESS);
                                                                                                                                                                eieuVarK.close();
                                                                                                                                                                return z2;
                                                                                                                                                            }
                                                                                                                                                        } catch (IllegalStateException e5) {
                                                                                                                                                            e = e5;
                                                                                                                                                            str2 = str7;
                                                                                                                                                        }
                                                                                                                                                    } catch (IllegalStateException e6) {
                                                                                                                                                        e = e6;
                                                                                                                                                        str2 = str7;
                                                                                                                                                        i5 = iMin;
                                                                                                                                                        ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", str3, 518, "VideoTranscoder.java")).q("Couldn't determine audio output format");
                                                                                                                                                        if (mediaCodec != null) {
                                                                                                                                                        }
                                                                                                                                                        this.b.seekTo(0L, 0);
                                                                                                                                                        eieuVar5 = eieuVar3;
                                                                                                                                                        mediaFormatCreateAudioFormat = null;
                                                                                                                                                        eieuVar4 = eieuVar5;
                                                                                                                                                        eieuVar4.close();
                                                                                                                                                        ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createAudioPipeline", 428, "VideoTranscoder.java")).D("containerInputFormat=%s, outputFormat=%s", mediaFormat3, mediaFormatCreateAudioFormat);
                                                                                                                                                        if (mediaFormatCreateAudioFormat != null) {
                                                                                                                                                        }
                                                                                                                                                        final cqwp cqwpVar422 = new cqwp(this.b, this.f, this.h);
                                                                                                                                                        long jA32 = this.w.a();
                                                                                                                                                        eieu eieuVarK922 = eiiy.k("VideoTranscoder#transcoding");
                                                                                                                                                        while (!this.j) {
                                                                                                                                                        }
                                                                                                                                                        eieuVarK922.close();
                                                                                                                                                        eieu eieuVarK1022 = eiiy.k("VideoTranscoder#stopMuxer");
                                                                                                                                                        this.i.stop();
                                                                                                                                                        eieuVarK1022.close();
                                                                                                                                                        File file22 = ((cqwk) cqwtVar).b;
                                                                                                                                                        this.k = file22.length();
                                                                                                                                                        long jA222 = this.w.a() - jA32;
                                                                                                                                                        if (!this.j) {
                                                                                                                                                        }
                                                                                                                                                        if (this.j) {
                                                                                                                                                        }
                                                                                                                                                        cqxnVar = this.m;
                                                                                                                                                        cqxnVar.h((int) this.k);
                                                                                                                                                        cqxnVar.k(Duration.ofMillis(jA222));
                                                                                                                                                        ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "transcodeInTrace", 343, "VideoTranscoder.java")).I("Encoded to %s bytes into %s in %s ms", Long.valueOf(this.k), file22, Long.valueOf(jA222));
                                                                                                                                                        if (!z2) {
                                                                                                                                                        }
                                                                                                                                                        cqxnVar.getClass();
                                                                                                                                                        cohd.b(str, new Runnable() { // from class: cqxc
                                                                                                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                                                            @Override // java.lang.Runnable
                                                                                                                                                            public final void run() {
                                                                                                                                                                cqxnVar.b();
                                                                                                                                                            }
                                                                                                                                                        });
                                                                                                                                                        cohd.b("VideoTranscoder#release", new Runnable() { // from class: cqxd
                                                                                                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                                                            @Override // java.lang.Runnable
                                                                                                                                                            public final void run() {
                                                                                                                                                                cqxk cqxkVar = this.a;
                                                                                                                                                                cqxk.c(cqxkVar.a);
                                                                                                                                                                cqxk.c(cqxkVar.b);
                                                                                                                                                                cqxk.b(cqxkVar.e);
                                                                                                                                                                cqwq cqwqVar2 = cqxkVar.d;
                                                                                                                                                                if (cqwqVar2 != null) {
                                                                                                                                                                    cqwqVar2.c.release();
                                                                                                                                                                }
                                                                                                                                                                cqxk.b(cqxkVar.g);
                                                                                                                                                                cqxk.b(cqxkVar.f);
                                                                                                                                                                cqxk.b(cqxkVar.h);
                                                                                                                                                                MediaMuxer mediaMuxer = cqxkVar.i;
                                                                                                                                                                if (mediaMuxer != null) {
                                                                                                                                                                    try {
                                                                                                                                                                        mediaMuxer.release();
                                                                                                                                                                    } catch (IllegalStateException e32) {
                                                                                                                                                                        ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e32)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "release", (char) 912, "VideoTranscoder.java")).q("Error releasing muxer");
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                cqwm cqwmVar2 = cqxkVar.c;
                                                                                                                                                                if (cqwmVar2 != null) {
                                                                                                                                                                    if (cqwmVar2.c != EGL14.EGL_NO_SURFACE) {
                                                                                                                                                                        EGL14.eglDestroySurface(cqwmVar2.a, cqwmVar2.c);
                                                                                                                                                                        EGL14.eglDestroyContext(cqwmVar2.a, cqwmVar2.b);
                                                                                                                                                                        EGL14.eglReleaseThread();
                                                                                                                                                                        EGL14.eglTerminate(cqwmVar2.a);
                                                                                                                                                                    }
                                                                                                                                                                    Surface surface = cqwmVar2.d;
                                                                                                                                                                    if (surface != null) {
                                                                                                                                                                        surface.release();
                                                                                                                                                                    }
                                                                                                                                                                    cqwmVar2.a = EGL14.EGL_NO_DISPLAY;
                                                                                                                                                                    cqwmVar2.b = EGL14.EGL_NO_CONTEXT;
                                                                                                                                                                    cqwmVar2.c = EGL14.EGL_NO_SURFACE;
                                                                                                                                                                    cqwmVar2.d = null;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        });
                                                                                                                                                        ((dzuc) this.x.b()).f(this.v, new dzfh("VideoTranscoder.transcode"), null, dzua.SUCCESS);
                                                                                                                                                        eieuVarK.close();
                                                                                                                                                        return z2;
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable th23) {
                                                                                                                                                    th = th23;
                                                                                                                                                    eieuVar3 = eieuVar3;
                                                                                                                                                    if (mediaCodec != null) {
                                                                                                                                                        try {
                                                                                                                                                            mediaCodec.release();
                                                                                                                                                        } catch (Throwable th24) {
                                                                                                                                                            th = th24;
                                                                                                                                                            th6 = th;
                                                                                                                                                            r26 = eieuVar3;
                                                                                                                                                            r26.close();
                                                                                                                                                            throw th6;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    this.b.seekTo(0L, 0);
                                                                                                                                                    throw th;
                                                                                                                                                }
                                                                                                                                            } catch (IllegalStateException e7) {
                                                                                                                                                e = e7;
                                                                                                                                                cqwpVar = cqwpVar3;
                                                                                                                                            }
                                                                                                                                        } catch (IllegalStateException e8) {
                                                                                                                                            e = e8;
                                                                                                                                            str2 = str7;
                                                                                                                                            i5 = iMin;
                                                                                                                                            mediaCodec = mediaCodec2;
                                                                                                                                            cqwpVar = cqwpVar3;
                                                                                                                                        } catch (Throwable th25) {
                                                                                                                                            th = th25;
                                                                                                                                            mediaCodec = mediaCodec2;
                                                                                                                                            eieuVar3 = eieuVar3;
                                                                                                                                            if (mediaCodec != null) {
                                                                                                                                            }
                                                                                                                                            this.b.seekTo(0L, 0);
                                                                                                                                            throw th;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        cqwpVar = cqwpVar3;
                                                                                                                                        str2 = str7;
                                                                                                                                        i5 = iMin;
                                                                                                                                        eieuVar3 = eieuVarK8;
                                                                                                                                        mediaCodec = mediaCodecCreateDecoderByType;
                                                                                                                                    }
                                                                                                                                    mediaCodecCreateDecoderByType = mediaCodec;
                                                                                                                                    eieuVarK8 = eieuVar3;
                                                                                                                                    iMin = i5;
                                                                                                                                    str7 = str2;
                                                                                                                                    cqwpVar3 = cqwpVar;
                                                                                                                                }
                                                                                                                                if (mediaCodec != null) {
                                                                                                                                    mediaCodec.release();
                                                                                                                                }
                                                                                                                                this.b.seekTo(0L, 0);
                                                                                                                                cqxn cqxnVar7 = this.m;
                                                                                                                                cqxnVar7.c(integer3);
                                                                                                                                cqxnVar7.d(string);
                                                                                                                                cqxnVar7.e(integer2);
                                                                                                                                mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", integer2, integer3);
                                                                                                                                eieuVar4 = eieuVar3;
                                                                                                                            } catch (IllegalStateException e9) {
                                                                                                                                e = e9;
                                                                                                                                cqwpVar = cqwpVar3;
                                                                                                                                str2 = str7;
                                                                                                                                i5 = iMin;
                                                                                                                                eieuVar3 = eieuVarK8;
                                                                                                                            }
                                                                                                                        } catch (Throwable th26) {
                                                                                                                            th = th26;
                                                                                                                            eieuVar3 = eieuVarK8;
                                                                                                                        }
                                                                                                                    } catch (IllegalStateException e10) {
                                                                                                                        e = e10;
                                                                                                                        cqwpVar = cqwpVar3;
                                                                                                                        str2 = str7;
                                                                                                                        i5 = iMin;
                                                                                                                        eieuVar3 = eieuVarK8;
                                                                                                                        mediaCodec = mediaCodecCreateDecoderByType;
                                                                                                                        str3 = "createAudioOutputFormat";
                                                                                                                    }
                                                                                                                } catch (IllegalStateException e11) {
                                                                                                                    e = e11;
                                                                                                                    cqwpVar = cqwpVar3;
                                                                                                                    str2 = str7;
                                                                                                                    i5 = iMin;
                                                                                                                    eieuVar3 = eieuVarK8;
                                                                                                                    str3 = "createAudioOutputFormat";
                                                                                                                    mediaCodec = null;
                                                                                                                } catch (Throwable th27) {
                                                                                                                    th = th27;
                                                                                                                    eieuVar3 = eieuVarK8;
                                                                                                                    mediaCodec = null;
                                                                                                                    if (mediaCodec != null) {
                                                                                                                    }
                                                                                                                    this.b.seekTo(0L, 0);
                                                                                                                    throw th;
                                                                                                                }
                                                                                                                eieuVar4.close();
                                                                                                                ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createAudioPipeline", 428, "VideoTranscoder.java")).D("containerInputFormat=%s, outputFormat=%s", mediaFormat3, mediaFormatCreateAudioFormat);
                                                                                                                if (mediaFormatCreateAudioFormat != null) {
                                                                                                                    eieu eieuVarK11 = eiiy.k("VideoTranscoder#configureAndStartAudioDecoder");
                                                                                                                    try {
                                                                                                                        MediaCodec mediaCodecCreateDecoderByType2 = MediaCodec.createDecoderByType(mediaFormat3.getString(str2));
                                                                                                                        this.f = mediaCodecCreateDecoderByType2;
                                                                                                                        mediaCodecCreateDecoderByType2.configure(mediaFormat3, (Surface) null, (MediaCrypto) null, 0);
                                                                                                                        this.f.start();
                                                                                                                        eieuVarK11.close();
                                                                                                                        eieu eieuVarK12 = eiiy.k("VideoTranscoder#configureAndStartAudioEncoder");
                                                                                                                        try {
                                                                                                                            mediaFormatCreateAudioFormat.setInteger("bitrate", i5);
                                                                                                                            mediaFormatCreateAudioFormat.setInteger("aac-profile", 5);
                                                                                                                            MediaCodec mediaCodecCreateByCodecName2 = MediaCodec.createByCodecName(this.r.getName());
                                                                                                                            this.h = mediaCodecCreateByCodecName2;
                                                                                                                            mediaCodecCreateByCodecName2.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
                                                                                                                            this.h.start();
                                                                                                                            eieuVarK12.close();
                                                                                                                        } finally {
                                                                                                                            try {
                                                                                                                                eieuVarK12.close();
                                                                                                                                throw th;
                                                                                                                            } catch (Throwable th28) {
                                                                                                                                th.addSuppressed(th28);
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } finally {
                                                                                                                        try {
                                                                                                                            eieuVarK11.close();
                                                                                                                            throw th;
                                                                                                                        } catch (Throwable th29) {
                                                                                                                            th.addSuppressed(th29);
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createAudioPipeline", 446, "VideoTranscoder.java")).D("VideoTranscode: audio track not found or missing required metadata: %s, %s", null, mediaFormat3);
                                                                                                                    this.b.release();
                                                                                                                    this.b = null;
                                                                                                                }
                                                                                                                final cqwp cqwpVar4222 = new cqwp(this.b, this.f, this.h);
                                                                                                                long jA322 = this.w.a();
                                                                                                                eieu eieuVarK9222 = eiiy.k("VideoTranscoder#transcoding");
                                                                                                                while (!this.j) {
                                                                                                                    try {
                                                                                                                        if (cqwpVar.d() && cqwpVar4222.d()) {
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        if (cqwpVar4222.c()) {
                                                                                                                            cqwpVar2 = cqwpVar;
                                                                                                                            h(cqwpVar2);
                                                                                                                        } else {
                                                                                                                            cqwpVar2 = cqwpVar;
                                                                                                                            if (cqwpVar2.c()) {
                                                                                                                                h(cqwpVar4222);
                                                                                                                            } else {
                                                                                                                                long j6 = cqwpVar4222.l;
                                                                                                                                long j7 = cqwpVar2.l;
                                                                                                                                long jMin = Math.min(j6, j7);
                                                                                                                                if (j6 == jMin) {
                                                                                                                                    h(cqwpVar4222);
                                                                                                                                }
                                                                                                                                if (j7 == jMin) {
                                                                                                                                    h(cqwpVar2);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (cqwpVar4222.c() && cqwpVar2.c()) {
                                                                                                                            cohd.b("VideoTranscoder#audioPipelineMux", new Runnable() { // from class: cqxj
                                                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                                @Override // java.lang.Runnable
                                                                                                                                public final void run() throws MediaCodec.CryptoException {
                                                                                                                                    cqwpVar4222.b(this.a.i);
                                                                                                                                }
                                                                                                                            });
                                                                                                                            cohd.b("VideoTranscoder#videoPipelineMux", new Runnable() { // from class: cqwy
                                                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                                @Override // java.lang.Runnable
                                                                                                                                public final void run() throws MediaCodec.CryptoException {
                                                                                                                                    cqwpVar2.b(this.a.i);
                                                                                                                                }
                                                                                                                            });
                                                                                                                        }
                                                                                                                        if (cqwpVar4222.e() && cqwpVar2.e()) {
                                                                                                                            cohd.b("VideoTranscoder#videoPipelineAddTrack", new Runnable() { // from class: cqwz
                                                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                                @Override // java.lang.Runnable
                                                                                                                                public final void run() {
                                                                                                                                    cqwpVar2.a(this.a.i);
                                                                                                                                }
                                                                                                                            });
                                                                                                                            cohd.b("VideoTranscoder#audioPipelineAddTrack", new Runnable() { // from class: cqxa
                                                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                                @Override // java.lang.Runnable
                                                                                                                                public final void run() {
                                                                                                                                    cqwpVar4222.a(this.a.i);
                                                                                                                                }
                                                                                                                            });
                                                                                                                            this.i.start();
                                                                                                                        }
                                                                                                                        cqwpVar = cqwpVar2;
                                                                                                                    } catch (Throwable th30) {
                                                                                                                        th7 = th30;
                                                                                                                        try {
                                                                                                                            eieuVarK9222.close();
                                                                                                                            throw th7;
                                                                                                                        } catch (Throwable th31) {
                                                                                                                            th7.addSuppressed(th31);
                                                                                                                            throw th7;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                eieuVarK9222.close();
                                                                                                                eieu eieuVarK10222 = eiiy.k("VideoTranscoder#stopMuxer");
                                                                                                                this.i.stop();
                                                                                                                eieuVarK10222.close();
                                                                                                                File file222 = ((cqwk) cqwtVar).b;
                                                                                                                this.k = file222.length();
                                                                                                                long jA2222 = this.w.a() - jA322;
                                                                                                                if (!this.j) {
                                                                                                                    long j8 = this.k;
                                                                                                                    z2 = j8 > 0 && j8 <= ((cqwk) cqwtVar).c;
                                                                                                                }
                                                                                                                if (this.j) {
                                                                                                                    this.m.p(3);
                                                                                                                } else if (z2) {
                                                                                                                    this.m.p(1);
                                                                                                                }
                                                                                                                cqxnVar = this.m;
                                                                                                                cqxnVar.h((int) this.k);
                                                                                                                cqxnVar.k(Duration.ofMillis(jA2222));
                                                                                                                ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "transcodeInTrace", 343, "VideoTranscoder.java")).I("Encoded to %s bytes into %s in %s ms", Long.valueOf(this.k), file222, Long.valueOf(jA2222));
                                                                                                                if (!z2 && !this.j) {
                                                                                                                    cqxnVar.p(3);
                                                                                                                    cqxnVar.r(3);
                                                                                                                    cqxnVar.b();
                                                                                                                }
                                                                                                                cqxnVar.getClass();
                                                                                                                cohd.b(str, new Runnable() { // from class: cqxc
                                                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                    @Override // java.lang.Runnable
                                                                                                                    public final void run() {
                                                                                                                        cqxnVar.b();
                                                                                                                    }
                                                                                                                });
                                                                                                                cohd.b("VideoTranscoder#release", new Runnable() { // from class: cqxd
                                                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                                    @Override // java.lang.Runnable
                                                                                                                    public final void run() {
                                                                                                                        cqxk cqxkVar = this.a;
                                                                                                                        cqxk.c(cqxkVar.a);
                                                                                                                        cqxk.c(cqxkVar.b);
                                                                                                                        cqxk.b(cqxkVar.e);
                                                                                                                        cqwq cqwqVar2 = cqxkVar.d;
                                                                                                                        if (cqwqVar2 != null) {
                                                                                                                            cqwqVar2.c.release();
                                                                                                                        }
                                                                                                                        cqxk.b(cqxkVar.g);
                                                                                                                        cqxk.b(cqxkVar.f);
                                                                                                                        cqxk.b(cqxkVar.h);
                                                                                                                        MediaMuxer mediaMuxer = cqxkVar.i;
                                                                                                                        if (mediaMuxer != null) {
                                                                                                                            try {
                                                                                                                                mediaMuxer.release();
                                                                                                                            } catch (IllegalStateException e32) {
                                                                                                                                ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e32)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "release", (char) 912, "VideoTranscoder.java")).q("Error releasing muxer");
                                                                                                                            }
                                                                                                                        }
                                                                                                                        cqwm cqwmVar2 = cqxkVar.c;
                                                                                                                        if (cqwmVar2 != null) {
                                                                                                                            if (cqwmVar2.c != EGL14.EGL_NO_SURFACE) {
                                                                                                                                EGL14.eglDestroySurface(cqwmVar2.a, cqwmVar2.c);
                                                                                                                                EGL14.eglDestroyContext(cqwmVar2.a, cqwmVar2.b);
                                                                                                                                EGL14.eglReleaseThread();
                                                                                                                                EGL14.eglTerminate(cqwmVar2.a);
                                                                                                                            }
                                                                                                                            Surface surface = cqwmVar2.d;
                                                                                                                            if (surface != null) {
                                                                                                                                surface.release();
                                                                                                                            }
                                                                                                                            cqwmVar2.a = EGL14.EGL_NO_DISPLAY;
                                                                                                                            cqwmVar2.b = EGL14.EGL_NO_CONTEXT;
                                                                                                                            cqwmVar2.c = EGL14.EGL_NO_SURFACE;
                                                                                                                            cqwmVar2.d = null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                });
                                                                                                                ((dzuc) this.x.b()).f(this.v, new dzfh("VideoTranscoder.transcode"), null, dzua.SUCCESS);
                                                                                                                eieuVarK.close();
                                                                                                                return z2;
                                                                                                            } catch (Throwable th32) {
                                                                                                                th = th32;
                                                                                                                eieuVar3 = eieuVarK8;
                                                                                                            }
                                                                                                        } catch (Throwable th33) {
                                                                                                            th6 = th33;
                                                                                                            r26.close();
                                                                                                            throw th6;
                                                                                                        }
                                                                                                    }
                                                                                                    this.i.stop();
                                                                                                    eieuVarK10222.close();
                                                                                                    File file2222 = ((cqwk) cqwtVar).b;
                                                                                                    this.k = file2222.length();
                                                                                                    long jA22222 = this.w.a() - jA322;
                                                                                                    if (!this.j) {
                                                                                                    }
                                                                                                    if (this.j) {
                                                                                                    }
                                                                                                    cqxnVar = this.m;
                                                                                                    cqxnVar.h((int) this.k);
                                                                                                    cqxnVar.k(Duration.ofMillis(jA22222));
                                                                                                    ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "transcodeInTrace", 343, "VideoTranscoder.java")).I("Encoded to %s bytes into %s in %s ms", Long.valueOf(this.k), file2222, Long.valueOf(jA22222));
                                                                                                    if (!z2) {
                                                                                                        cqxnVar.p(3);
                                                                                                        cqxnVar.r(3);
                                                                                                        cqxnVar.b();
                                                                                                    }
                                                                                                    cqxnVar.getClass();
                                                                                                    cohd.b(str, new Runnable() { // from class: cqxc
                                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                        @Override // java.lang.Runnable
                                                                                                        public final void run() {
                                                                                                            cqxnVar.b();
                                                                                                        }
                                                                                                    });
                                                                                                    cohd.b("VideoTranscoder#release", new Runnable() { // from class: cqxd
                                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                        @Override // java.lang.Runnable
                                                                                                        public final void run() {
                                                                                                            cqxk cqxkVar = this.a;
                                                                                                            cqxk.c(cqxkVar.a);
                                                                                                            cqxk.c(cqxkVar.b);
                                                                                                            cqxk.b(cqxkVar.e);
                                                                                                            cqwq cqwqVar2 = cqxkVar.d;
                                                                                                            if (cqwqVar2 != null) {
                                                                                                                cqwqVar2.c.release();
                                                                                                            }
                                                                                                            cqxk.b(cqxkVar.g);
                                                                                                            cqxk.b(cqxkVar.f);
                                                                                                            cqxk.b(cqxkVar.h);
                                                                                                            MediaMuxer mediaMuxer = cqxkVar.i;
                                                                                                            if (mediaMuxer != null) {
                                                                                                                try {
                                                                                                                    mediaMuxer.release();
                                                                                                                } catch (IllegalStateException e32) {
                                                                                                                    ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e32)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "release", (char) 912, "VideoTranscoder.java")).q("Error releasing muxer");
                                                                                                                }
                                                                                                            }
                                                                                                            cqwm cqwmVar2 = cqxkVar.c;
                                                                                                            if (cqwmVar2 != null) {
                                                                                                                if (cqwmVar2.c != EGL14.EGL_NO_SURFACE) {
                                                                                                                    EGL14.eglDestroySurface(cqwmVar2.a, cqwmVar2.c);
                                                                                                                    EGL14.eglDestroyContext(cqwmVar2.a, cqwmVar2.b);
                                                                                                                    EGL14.eglReleaseThread();
                                                                                                                    EGL14.eglTerminate(cqwmVar2.a);
                                                                                                                }
                                                                                                                Surface surface = cqwmVar2.d;
                                                                                                                if (surface != null) {
                                                                                                                    surface.release();
                                                                                                                }
                                                                                                                cqwmVar2.a = EGL14.EGL_NO_DISPLAY;
                                                                                                                cqwmVar2.b = EGL14.EGL_NO_CONTEXT;
                                                                                                                cqwmVar2.c = EGL14.EGL_NO_SURFACE;
                                                                                                                cqwmVar2.d = null;
                                                                                                            }
                                                                                                        }
                                                                                                    });
                                                                                                    ((dzuc) this.x.b()).f(this.v, new dzfh("VideoTranscoder.transcode"), null, dzua.SUCCESS);
                                                                                                    eieuVarK.close();
                                                                                                    return z2;
                                                                                                } catch (Throwable th34) {
                                                                                                }
                                                                                                mediaFormatCreateAudioFormat = null;
                                                                                                eieuVar4 = eieuVar5;
                                                                                                eieuVar4.close();
                                                                                                ((eksl) cqxo.a.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createAudioPipeline", 428, "VideoTranscoder.java")).D("containerInputFormat=%s, outputFormat=%s", mediaFormat3, mediaFormatCreateAudioFormat);
                                                                                                if (mediaFormatCreateAudioFormat != null) {
                                                                                                }
                                                                                                final cqwp cqwpVar42222 = new cqwp(this.b, this.f, this.h);
                                                                                                long jA3222 = this.w.a();
                                                                                                eieu eieuVarK92222 = eiiy.k("VideoTranscoder#transcoding");
                                                                                                while (!this.j) {
                                                                                                }
                                                                                                eieuVarK92222.close();
                                                                                                eieu eieuVarK102222 = eiiy.k("VideoTranscoder#stopMuxer");
                                                                                            } catch (Throwable th35) {
                                                                                                th5 = th35;
                                                                                            }
                                                                                        } else {
                                                                                            d3 = i7;
                                                                                            d4 = 0.98d;
                                                                                        }
                                                                                        i4 = (int) (d3 * d4);
                                                                                        mediaFormatCreateVideoFormat.setInteger("bitrate", i4);
                                                                                        mediaFormatCreateVideoFormat.setInteger("frame-rate", iRound);
                                                                                        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 100);
                                                                                        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                            mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 2);
                                                                                        }
                                                                                        MediaCodec mediaCodecCreateByCodecName3 = MediaCodec.createByCodecName(this.q.getName());
                                                                                        this.g = mediaCodecCreateByCodecName3;
                                                                                        mediaCodecCreateByCodecName3.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                                                                                        this.c = new cqwm(this.g.createInputSurface());
                                                                                        this.g.start();
                                                                                        cqwmVar = this.c;
                                                                                        eGLDisplay = cqwmVar.a;
                                                                                        eGLSurface = cqwmVar.c;
                                                                                        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, cqwmVar.b)) {
                                                                                        }
                                                                                    } else if (i9 == 0) {
                                                                                        this.i.setOrientationHint(i2);
                                                                                        z = i2 % 180 == 90;
                                                                                        iMax = iE2;
                                                                                        i3 = iE;
                                                                                        if (z) {
                                                                                        }
                                                                                        cqxnVar4.n(mediaFormat2.getString("mime"));
                                                                                        cqxnVar4.l(iRound);
                                                                                        double d112 = i3;
                                                                                        int i102 = i3;
                                                                                        double d122 = iMax;
                                                                                        double d132 = d112 / d122;
                                                                                        if (!z4) {
                                                                                        }
                                                                                        if (dSqrt < d) {
                                                                                        }
                                                                                        double d152 = iMax2 / iMax;
                                                                                        ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createVideoOutputFormat", 669, "VideoTranscoder.java")).J("inputWidth=%s, inputHeight=%s, width=%s, height=%s", Integer.valueOf(iE), Integer.valueOf(iE2), Integer.valueOf(iMax2), Integer.valueOf(iMax));
                                                                                        ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createVideoOutputFormat", 672, "VideoTranscoder.java")).I("aspect=%s, outputAspect=%s, maxHeight=%s", Double.valueOf(d132), Double.valueOf(d152), Double.valueOf(d2));
                                                                                        MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/avc", iMax2, iMax);
                                                                                        if (!z4) {
                                                                                        }
                                                                                        i4 = (int) (d3 * d4);
                                                                                        mediaFormatCreateVideoFormat2.setInteger("bitrate", i4);
                                                                                        mediaFormatCreateVideoFormat2.setInteger("frame-rate", iRound);
                                                                                        mediaFormatCreateVideoFormat2.setInteger("i-frame-interval", 100);
                                                                                        mediaFormatCreateVideoFormat2.setInteger("color-format", 2130708361);
                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                        }
                                                                                        MediaCodec mediaCodecCreateByCodecName32 = MediaCodec.createByCodecName(this.q.getName());
                                                                                        this.g = mediaCodecCreateByCodecName32;
                                                                                        mediaCodecCreateByCodecName32.configure(mediaFormatCreateVideoFormat2, (Surface) null, (MediaCrypto) null, 1);
                                                                                        this.c = new cqwm(this.g.createInputSurface());
                                                                                        this.g.start();
                                                                                        cqwmVar = this.c;
                                                                                        eGLDisplay = cqwmVar.a;
                                                                                        eGLSurface = cqwmVar.c;
                                                                                        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, cqwmVar.b)) {
                                                                                        }
                                                                                    } else {
                                                                                        if (i9 % 180 == 90) {
                                                                                            i3 = iE2;
                                                                                            iMax = iE;
                                                                                        }
                                                                                        z = false;
                                                                                        if (z) {
                                                                                        }
                                                                                        cqxnVar4.n(mediaFormat2.getString("mime"));
                                                                                        cqxnVar4.l(iRound);
                                                                                        double d1122 = i3;
                                                                                        int i1022 = i3;
                                                                                        double d1222 = iMax;
                                                                                        double d1322 = d1122 / d1222;
                                                                                        if (!z4) {
                                                                                        }
                                                                                        if (dSqrt < d) {
                                                                                        }
                                                                                        double d1522 = iMax2 / iMax;
                                                                                        ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createVideoOutputFormat", 669, "VideoTranscoder.java")).J("inputWidth=%s, inputHeight=%s, width=%s, height=%s", Integer.valueOf(iE), Integer.valueOf(iE2), Integer.valueOf(iMax2), Integer.valueOf(iMax));
                                                                                        ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "createVideoOutputFormat", 672, "VideoTranscoder.java")).I("aspect=%s, outputAspect=%s, maxHeight=%s", Double.valueOf(d1322), Double.valueOf(d1522), Double.valueOf(d2));
                                                                                        MediaFormat mediaFormatCreateVideoFormat22 = MediaFormat.createVideoFormat("video/avc", iMax2, iMax);
                                                                                        if (!z4) {
                                                                                        }
                                                                                        i4 = (int) (d3 * d4);
                                                                                        mediaFormatCreateVideoFormat22.setInteger("bitrate", i4);
                                                                                        mediaFormatCreateVideoFormat22.setInteger("frame-rate", iRound);
                                                                                        mediaFormatCreateVideoFormat22.setInteger("i-frame-interval", 100);
                                                                                        mediaFormatCreateVideoFormat22.setInteger("color-format", 2130708361);
                                                                                        if (Build.VERSION.SDK_INT >= 31) {
                                                                                        }
                                                                                        MediaCodec mediaCodecCreateByCodecName322 = MediaCodec.createByCodecName(this.q.getName());
                                                                                        this.g = mediaCodecCreateByCodecName322;
                                                                                        mediaCodecCreateByCodecName322.configure(mediaFormatCreateVideoFormat22, (Surface) null, (MediaCrypto) null, 1);
                                                                                        this.c = new cqwm(this.g.createInputSurface());
                                                                                        this.g.start();
                                                                                        cqwmVar = this.c;
                                                                                        eGLDisplay = cqwmVar.a;
                                                                                        eGLSurface = cqwmVar.c;
                                                                                        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, cqwmVar.b)) {
                                                                                        }
                                                                                    }
                                                                                    eieuVarK6.close();
                                                                                    throw th4;
                                                                                }
                                                                                this.o = 0.06d;
                                                                                this.p = 0.72d;
                                                                                eieuVarK6.close();
                                                                                throw th4;
                                                                            } catch (Throwable th36) {
                                                                                th4.addSuppressed(th36);
                                                                                throw th4;
                                                                            }
                                                                            str = "VideoTranscoder#logStats";
                                                                            if (this.s != null) {
                                                                            }
                                                                            int i72 = i6 - iMin;
                                                                            ((eksl) ekspVar.n().h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "transcodeInTrace", 274, "VideoTranscoder.java")).u("a/v bitrate=%s/%s", iMin, i72);
                                                                            ?? r262 = 5242880;
                                                                            if (((cqwk) cqwtVar).e) {
                                                                            }
                                                                            MediaFormat mediaFormat22 = this.t;
                                                                            int i82 = this.u;
                                                                            eieu eieuVarK62 = eiiy.k("VideoTranscoder#configureAndStartVideoEncoder");
                                                                            boolean z42 = z3;
                                                                            int iE5 = e(mediaFormat22, "width");
                                                                            int iE22 = e(mediaFormat22, "height");
                                                                            int i92 = i(mediaFormat22);
                                                                            if (i92 == 0) {
                                                                            }
                                                                            cqxnVar4.o(iE5);
                                                                            cqxnVar4.m(iE22);
                                                                            if (i2 == 0) {
                                                                            }
                                                                        } catch (IOException e12) {
                                                                            e = e12;
                                                                            cqxn cqxnVar522 = this.m;
                                                                            cqxnVar522.q(4);
                                                                            if (!(e instanceof cqxm)) {
                                                                            }
                                                                            if (e instanceof IOException) {
                                                                            }
                                                                            throw new cqxm("MediaCodec failed", e);
                                                                        } catch (IllegalStateException e13) {
                                                                            e = e13;
                                                                            cqxn cqxnVar5222 = this.m;
                                                                            cqxnVar5222.q(4);
                                                                            if (!(e instanceof cqxm)) {
                                                                            }
                                                                            if (e instanceof IOException) {
                                                                            }
                                                                            throw new cqxm("MediaCodec failed", e);
                                                                        } catch (Throwable th37) {
                                                                            th = th37;
                                                                            str4 = "VideoTranscoder#logStats";
                                                                            str6 = "VideoTranscoder.transcode";
                                                                            str5 = "VideoTranscoder#release";
                                                                        }
                                                                    } catch (Throwable th38) {
                                                                        th = th38;
                                                                    }
                                                                } catch (IOException e14) {
                                                                    e = e14;
                                                                    cqxn cqxnVar52222 = this.m;
                                                                    cqxnVar52222.q(4);
                                                                    if (!(e instanceof cqxm)) {
                                                                    }
                                                                    if (e instanceof IOException) {
                                                                    }
                                                                    throw new cqxm("MediaCodec failed", e);
                                                                } catch (IllegalStateException e15) {
                                                                    e = e15;
                                                                    cqxn cqxnVar522222 = this.m;
                                                                    cqxnVar522222.q(4);
                                                                    if (!(e instanceof cqxm)) {
                                                                    }
                                                                    if (e instanceof IOException) {
                                                                    }
                                                                    throw new cqxm("MediaCodec failed", e);
                                                                } catch (Throwable th39) {
                                                                    th = th39;
                                                                    str6 = "VideoTranscoder.transcode";
                                                                    str4 = "VideoTranscoder#logStats";
                                                                    str5 = "VideoTranscoder#release";
                                                                    final cqxn cqxnVar62 = this.m;
                                                                    cqxnVar62.getClass();
                                                                    cohd.b(str4, new Runnable() { // from class: cqxc
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            cqxnVar62.b();
                                                                        }
                                                                    });
                                                                    cohd.b(str5, new Runnable() { // from class: cqxd
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            cqxk cqxkVar = this.a;
                                                                            cqxk.c(cqxkVar.a);
                                                                            cqxk.c(cqxkVar.b);
                                                                            cqxk.b(cqxkVar.e);
                                                                            cqwq cqwqVar2 = cqxkVar.d;
                                                                            if (cqwqVar2 != null) {
                                                                                cqwqVar2.c.release();
                                                                            }
                                                                            cqxk.b(cqxkVar.g);
                                                                            cqxk.b(cqxkVar.f);
                                                                            cqxk.b(cqxkVar.h);
                                                                            MediaMuxer mediaMuxer = cqxkVar.i;
                                                                            if (mediaMuxer != null) {
                                                                                try {
                                                                                    mediaMuxer.release();
                                                                                } catch (IllegalStateException e32) {
                                                                                    ((eksl) ((eksl) ((eksl) cqxo.a.i()).g(e32)).h("com/google/android/apps/messaging/shared/util/media/video/VideoTranscoder", "release", (char) 912, "VideoTranscoder.java")).q("Error releasing muxer");
                                                                                }
                                                                            }
                                                                            cqwm cqwmVar2 = cqxkVar.c;
                                                                            if (cqwmVar2 != null) {
                                                                                if (cqwmVar2.c != EGL14.EGL_NO_SURFACE) {
                                                                                    EGL14.eglDestroySurface(cqwmVar2.a, cqwmVar2.c);
                                                                                    EGL14.eglDestroyContext(cqwmVar2.a, cqwmVar2.b);
                                                                                    EGL14.eglReleaseThread();
                                                                                    EGL14.eglTerminate(cqwmVar2.a);
                                                                                }
                                                                                Surface surface = cqwmVar2.d;
                                                                                if (surface != null) {
                                                                                    surface.release();
                                                                                }
                                                                                cqwmVar2.a = EGL14.EGL_NO_DISPLAY;
                                                                                cqwmVar2.b = EGL14.EGL_NO_CONTEXT;
                                                                                cqwmVar2.c = EGL14.EGL_NO_SURFACE;
                                                                                cqwmVar2.d = null;
                                                                            }
                                                                        }
                                                                    });
                                                                    ((dzuc) this.x.b()).f(this.v, new dzfh(str6), null, dzua.SUCCESS);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th40) {
                                                                th = th40;
                                                                th2 = th;
                                                                eieuVar2.close();
                                                                throw th2;
                                                            }
                                                        } catch (Throwable th41) {
                                                            th = th41;
                                                            j = 0;
                                                            i = 0;
                                                            try {
                                                                mediaExtractor.seekTo(j, i);
                                                                throw th;
                                                            } catch (Throwable th42) {
                                                                th = th42;
                                                            }
                                                        }
                                                    } catch (Throwable th43) {
                                                        th = th43;
                                                        j = 0;
                                                        i = 0;
                                                        mediaExtractor.seekTo(j, i);
                                                        throw th;
                                                    }
                                                } else {
                                                    eieuVar2 = eieuVarK4;
                                                    iJ = 5;
                                                    if (iJ != 5) {
                                                    }
                                                }
                                            } catch (Throwable th44) {
                                                th = th44;
                                                eieuVar2 = eieuVarK4;
                                                j = 0;
                                                i = 0;
                                                mediaExtractor.seekTo(j, i);
                                                throw th;
                                            }
                                        } else {
                                            eieuVar2 = eieuVarK4;
                                            if (iJ != 5) {
                                            }
                                        }
                                    } catch (Throwable th45) {
                                        th = th45;
                                        eieuVar2 = eieuVarK4;
                                    }
                                } catch (Throwable th46) {
                                    th = th46;
                                    eieuVar2 = eieuVarK4;
                                }
                                th2 = th;
                                try {
                                    eieuVar2.close();
                                    throw th2;
                                } catch (Throwable th47) {
                                    th2.addSuppressed(th47);
                                    throw th2;
                                }
                            } finally {
                                try {
                                    eieuVarK3.close();
                                    throw th;
                                } catch (Throwable th48) {
                                    th.addSuppressed(th48);
                                }
                            }
                        } finally {
                            try {
                                eieuVarK2.close();
                                throw th;
                            } catch (Throwable th49) {
                                th.addSuppressed(th49);
                            }
                        }
                    } catch (IOException e16) {
                        e = e16;
                    } catch (IllegalStateException e17) {
                        e = e17;
                    }
                } catch (IOException e18) {
                    e = e18;
                    cqxn cqxnVar5222222 = this.m;
                    cqxnVar5222222.q(4);
                    if (!(e instanceof cqxm)) {
                    }
                    if (e instanceof IOException) {
                    }
                    throw new cqxm("MediaCodec failed", e);
                } catch (IllegalStateException e19) {
                    e = e19;
                    cqxn cqxnVar52222222 = this.m;
                    cqxnVar52222222.q(4);
                    if (!(e instanceof cqxm)) {
                    }
                    if (e instanceof IOException) {
                    }
                    throw new cqxm("MediaCodec failed", e);
                } catch (Throwable th50) {
                    th = th50;
                    str6 = "VideoTranscoder.transcode";
                    str4 = "VideoTranscoder#logStats";
                }
            } catch (Throwable th51) {
                th = th51;
            }
        } catch (Throwable th52) {
            th = th52;
            th = th;
            eieuVar.close();
            throw th;
        }
    }
}
