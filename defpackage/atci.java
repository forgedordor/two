package defpackage;

import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import org.chromium.net.CronetEngine;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class atci implements atcm {
    public static final eksp a = eksp.c("BugleFileTransfer");
    static final cczi b = cdag.e(cdag.b, "ft_http_request_connect_timeout_millis", 15000);
    static final cczi c = cdag.e(cdag.b, "ft_http_request_read_timeout_millis", 10000);
    private final eosd d;
    private final UrlRequest e;
    private ScheduledFuture f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atci(final eosd eosdVar, fcsu fcsuVar, String str, UrlRequest.Callback callback, ekhe ekheVar, Optional optional, atbr atbrVar) {
        this.d = eosdVar;
        final UrlRequest.Builder trafficStatsTag = ((CronetEngine) fcsuVar.b()).newUrlRequestBuilder(str, new atch(this, callback), eosdVar).setHttpMethod(atbrVar.toString()).setTrafficStatsTag(8194);
        ekqg ekqgVarListIterator = ekheVar.u().listIterator();
        while (ekqgVarListIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) ekqgVarListIterator.next();
            trafficStatsTag.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        optional.ifPresent(new Consumer() { // from class: atcg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                eksp ekspVar = atci.a;
                trafficStatsTag.setUploadDataProvider((UploadDataProvider) obj, eosdVar);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        this.e = trafficStatsTag.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(int i) {
        this.f = this.d.schedule(new Runnable() { // from class: atcf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ((eksl) ((eksl) atci.a.i()).h("com/google/android/apps/messaging/shared/chatapi/filetransfer/MonitoredUrlRequest", "startTimer", 99, "MonitoredUrlRequest.java")).q("HTTP transaction timed out. Canceling file transfer.");
                this.a.a();
            }
        }, i, TimeUnit.MILLISECONDS);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atcm
    public final void a() {
        this.e.cancel();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atcm
    public final void b() {
        eksl ekslVar = (eksl) a.o().h("com/google/android/apps/messaging/shared/chatapi/filetransfer/MonitoredUrlRequest", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 81, "MonitoredUrlRequest.java");
        cczi ccziVar = b;
        ekslVar.t("HTTP request starting, starting connection timer (%d millis)", ccziVar.e());
        e(((Integer) ccziVar.e()).intValue());
        this.e.start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        ScheduledFuture scheduledFuture = this.f;
        scheduledFuture.getClass();
        scheduledFuture.cancel(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i) {
        c();
        e(i);
    }
}
