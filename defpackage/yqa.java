package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import j$.time.Duration;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yqa implements yov {
    public final Context a;
    public final Uri b;
    public MediaPlayer d;
    public long h;
    public boolean k;
    public Long l;
    private final AudioManager m;
    private final fdjx n;
    private final fdjx o;
    private final eigp p;
    private final Duration q;
    private AudioFocusRequest r;
    private fdlr u;
    private fdlr v;
    private final int w;
    private final aiqb x;
    public final ekrg c = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/audio/BugleAudioPlayer");
    private final AudioAttributes s = new AudioAttributes.Builder().setContentType(2).setUsage(1).build();
    private final fdap t = new fdap() { // from class: yps
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) throws IllegalStateException, IOException, IllegalArgumentException {
            int iIntValue = ((Integer) obj).intValue();
            yqa yqaVar = this.a;
            if (iIntValue == -2 || iIntValue == -1) {
                yqaVar.g();
            } else if (iIntValue == 1) {
                yqaVar.h();
            }
            return fctx.a;
        }
    };
    public final fduf e = fdvf.a(false);
    public final fduf f = fdvf.a(false);
    public final fduf g = fdvf.a(false);
    public final fduf i = fdvf.a(null);
    public final fduf j = fdvf.a(null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yqa(AudioManager audioManager, Context context, fdjx fdjxVar, fdjx fdjxVar2, aiqb aiqbVar, eigp eigpVar, Uri uri, Duration duration, int i) {
        this.m = audioManager;
        this.a = context;
        this.n = fdjxVar;
        this.o = fdjxVar2;
        this.x = aiqbVar;
        this.p = eigpVar;
        this.b = uri;
        this.q = duration;
        this.w = i;
        this.h = duration.toMillis();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(final boolean z) throws IllegalArgumentException {
        this.e.f(true);
        MediaPlayer mediaPlayerA = cqwh.a();
        mediaPlayerA.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: ypo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException {
                yqa yqaVar = this.a;
                yqaVar.i.f(0L);
                mediaPlayer.seekTo(0);
                yqaVar.g.f(false);
                yqaVar.m();
            }
        });
        mediaPlayerA.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: ypp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException, IOException, IllegalArgumentException {
                long duration = mediaPlayer.getDuration();
                yqa yqaVar = this.a;
                yqaVar.h = duration;
                yqaVar.k = true;
                yqaVar.e.f(false);
                Long l = yqaVar.l;
                if (l != null) {
                    mediaPlayer.seekTo((int) l.longValue());
                }
                yqaVar.l = null;
                fduf fdufVar = yqaVar.j;
                Float f = (Float) fdufVar.c();
                if (f != null) {
                    long jFloatValue = (long) (f.floatValue() * yqaVar.h);
                    yqaVar.i.f(Long.valueOf(jFloatValue));
                    mediaPlayer.seekTo((int) jFloatValue);
                }
                boolean z2 = z;
                fdufVar.f(null);
                if (z2) {
                    yqaVar.h();
                }
            }
        });
        mediaPlayerA.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: ypq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                mediaPlayer.getClass();
                yqa yqaVar = this.a;
                ((ekrd) yqaVar.c.h().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/audio/BugleAudioPlayer", "prepare$lambda$8$lambda$6", 164, "BugleAudioPlayer.kt")).u("Failed to prepare audio file, %d, %d", i, i2);
                yqaVar.f.f(true);
                yqaVar.e.f(false);
                return true;
            }
        });
        mediaPlayerA.setAudioAttributes(this.s);
        fdlr fdlrVar = this.v;
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
        fdjx fdjxVar = this.o;
        fcyi fcyiVar = fcyi.a;
        this.v = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new ypt(null, this));
        this.d = mediaPlayerA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o() {
        fdlr fdlrVar = this.u;
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
        this.u = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yov
    public final long a() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yov
    public final /* synthetic */ fdpl b() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yov
    public final /* synthetic */ fdpl c() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yov
    public final /* synthetic */ fdpl d() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yov
    public final /* synthetic */ fdpl e() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yov
    public final /* synthetic */ fdpl f() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yov
    public final void g() throws IllegalStateException {
        if (this.k) {
            fduf fdufVar = this.g;
            if (((Boolean) fdufVar.c()).booleanValue() && this.d != null) {
                this.x.b(this.w, this.q.getSeconds());
                MediaPlayer mediaPlayer = this.d;
                mediaPlayer.getClass();
                mediaPlayer.pause();
                m();
                fdufVar.f(false);
                o();
                return;
            }
        }
        ((ekrd) this.c.h().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/audio/BugleAudioPlayer", "pause", 199, "BugleAudioPlayer.kt")).t("Failed to pause audio file, %b", Boolean.valueOf(this.k));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008f A[Catch: all -> 0x00ac, TRY_LEAVE, TryCatch #0 {all -> 0x00ac, blocks: (B:7:0x0013, B:13:0x0044, B:15:0x0052, B:17:0x0056, B:19:0x0076, B:20:0x0079, B:21:0x008f), top: B:29:0x0013 }] */
    @Override // defpackage.yov
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() throws IOException, IllegalArgumentException {
        if (!this.k) {
            n(true);
            return;
        }
        eieh eiehVarA = this.p.a("BugleAudioPlayer#play");
        try {
            AudioFocusRequest.Builder acceptsDelayedFocusGain = new AudioFocusRequest.Builder(1).setAudioAttributes(this.s).setAcceptsDelayedFocusGain(true);
            final fdap fdapVar = this.t;
            AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: ypr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i) {
                    fdapVar.invoke(Integer.valueOf(i));
                }
            }).build();
            this.r = audioFocusRequestBuild;
            AudioManager audioManager = this.m;
            audioFocusRequestBuild.getClass();
            boolean z = audioManager.requestAudioFocus(audioFocusRequestBuild) == 1;
            if (z) {
                fduf fdufVar = this.g;
                if (((Boolean) fdufVar.c()).booleanValue() || this.d == null) {
                    ((ekrd) this.c.h().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/audio/BugleAudioPlayer", "play", 125, "BugleAudioPlayer.kt")).H("Failed to play audio file, %b, %b", z, this.k);
                } else {
                    this.x.c(this.w, this.q.getSeconds());
                    MediaPlayer mediaPlayer = this.d;
                    mediaPlayer.getClass();
                    mediaPlayer.start();
                    fdufVar.f(true);
                    fdlr fdlrVar = this.u;
                    if (fdlrVar != null) {
                        fdlrVar.t(null);
                    }
                    this.u = fdin.b(this.n, eicg.a(fcyi.a), fdjz.a, new ypy(null, this));
                }
            }
            fczl.a(eiehVarA, null);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yov
    public final void i() {
        o();
        fdlr fdlrVar = this.v;
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
        this.v = null;
        MediaPlayer mediaPlayer = this.d;
        if (mediaPlayer != null) {
            cqwh.b(mediaPlayer);
        }
        this.l = (Long) this.i.c();
        this.k = false;
        this.e.f(false);
        this.g.f(false);
        this.d = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yov
    public final void j() {
        auvw.k(this.n, null, null, new ypx(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yov
    public final void k() {
        o();
        MediaPlayer mediaPlayer = this.d;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
        this.k = false;
        this.e.f(false);
        this.g.f(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yov
    public final void l(float f) throws IllegalStateException, IllegalArgumentException {
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("Progress must be value [0-1]");
        }
        ekrg ekrgVar = this.c;
        ekrd ekrdVar = (ekrd) ekrgVar.h().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/audio/BugleAudioPlayer", "seek", 214, "BugleAudioPlayer.kt");
        Float fValueOf = Float.valueOf(f);
        ekrdVar.t("Seeking to position: %s", fValueOf);
        this.x.d(this.w, this.q.getSeconds());
        if (!this.k || this.d == null) {
            ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/audio/BugleAudioPlayer", "seek", 221, "BugleAudioPlayer.kt")).q("AudioPlayer not prepared. Preparing and then seeking to position.");
            this.j.f(fValueOf);
            n(false);
        } else {
            float f2 = this.h * f;
            this.i.f(Long.valueOf((long) f2));
            MediaPlayer mediaPlayer = this.d;
            mediaPlayer.getClass();
            mediaPlayer.seekTo((int) f2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        AudioFocusRequest audioFocusRequest = this.r;
        if (audioFocusRequest != null) {
            this.m.abandonAudioFocusRequest(audioFocusRequest);
        }
    }
}
