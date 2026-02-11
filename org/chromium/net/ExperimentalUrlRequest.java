package org.chromium.net;

import java.util.concurrent.Executor;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlRequest;

/* compiled from: PG */
@Deprecated
/* loaded from: classes6.dex */
public abstract class ExperimentalUrlRequest extends UrlRequest {

    /* compiled from: PG */
    @Deprecated
    public static abstract class Builder extends UrlRequest.Builder {
        public static final int DEFAULT_IDEMPOTENCY = 0;
        public static final int IDEMPOTENT = 1;
        public static final int NOT_IDEMPOTENT = 2;

        /* JADX DEBUG: Method merged with bridge method: addHeader(Ljava/lang/String;Ljava/lang/String;)Lorg/chromium/net/UrlRequest$Builder; */
        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder addHeader(String str, String str2);

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: addRequestAnnotation(Ljava/lang/Object;)Lorg/chromium/net/UrlRequest$Builder; */
        @Override // org.chromium.net.UrlRequest.Builder
        public Builder addRequestAnnotation(Object obj) {
            return this;
        }

        /* JADX DEBUG: Method merged with bridge method: allowDirectExecutor()Lorg/chromium/net/UrlRequest$Builder; */
        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder allowDirectExecutor();

        /* JADX DEBUG: Method merged with bridge method: build()Lorg/chromium/net/UrlRequest; */
        @Override // org.chromium.net.UrlRequest.Builder
        public abstract ExperimentalUrlRequest build();

        /* JADX DEBUG: Method merged with bridge method: disableCache()Lorg/chromium/net/UrlRequest$Builder; */
        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder disableCache();

        /* JADX DEBUG: Method merged with bridge method: setHttpMethod(Ljava/lang/String;)Lorg/chromium/net/UrlRequest$Builder; */
        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder setHttpMethod(String str);

        /* JADX DEBUG: Method merged with bridge method: setPriority(I)Lorg/chromium/net/UrlRequest$Builder; */
        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder setPriority(int i);

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: setRequestFinishedListener(Lorg/chromium/net/RequestFinishedInfo$Listener;)Lorg/chromium/net/UrlRequest$Builder; */
        @Override // org.chromium.net.UrlRequest.Builder
        public Builder setRequestFinishedListener(RequestFinishedInfo.Listener listener) {
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: setTrafficStatsTag(I)Lorg/chromium/net/UrlRequest$Builder; */
        @Override // org.chromium.net.UrlRequest.Builder
        public Builder setTrafficStatsTag(int i) {
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: setTrafficStatsUid(I)Lorg/chromium/net/UrlRequest$Builder; */
        @Override // org.chromium.net.UrlRequest.Builder
        public Builder setTrafficStatsUid(int i) {
            return this;
        }

        /* JADX DEBUG: Method merged with bridge method: setUploadDataProvider(Lorg/chromium/net/UploadDataProvider;Ljava/util/concurrent/Executor;)Lorg/chromium/net/UrlRequest$Builder; */
        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder setUploadDataProvider(UploadDataProvider uploadDataProvider, Executor executor);

        public Builder disableConnectionMigration() {
            return this;
        }

        public Builder setIdempotency(int i) {
            return this;
        }
    }
}
