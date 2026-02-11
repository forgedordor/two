package org.chromium.net;

import org.chromium.net.BidirectionalStream;

/* compiled from: PG */
@Deprecated
/* loaded from: classes6.dex */
public abstract class ExperimentalBidirectionalStream extends BidirectionalStream {

    /* compiled from: PG */
    @Deprecated
    public static abstract class Builder extends BidirectionalStream.Builder {
        /* JADX DEBUG: Method merged with bridge method: addHeader(Ljava/lang/String;Ljava/lang/String;)Lorg/chromium/net/BidirectionalStream$Builder; */
        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder addHeader(String str, String str2);

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: addRequestAnnotation(Ljava/lang/Object;)Lorg/chromium/net/BidirectionalStream$Builder; */
        @Override // org.chromium.net.BidirectionalStream.Builder
        public Builder addRequestAnnotation(Object obj) {
            return this;
        }

        /* JADX DEBUG: Method merged with bridge method: build()Lorg/chromium/net/BidirectionalStream; */
        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract ExperimentalBidirectionalStream build();

        /* JADX DEBUG: Method merged with bridge method: delayRequestHeadersUntilFirstFlush(Z)Lorg/chromium/net/BidirectionalStream$Builder; */
        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder delayRequestHeadersUntilFirstFlush(boolean z);

        /* JADX DEBUG: Method merged with bridge method: setHttpMethod(Ljava/lang/String;)Lorg/chromium/net/BidirectionalStream$Builder; */
        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder setHttpMethod(String str);

        /* JADX DEBUG: Method merged with bridge method: setPriority(I)Lorg/chromium/net/BidirectionalStream$Builder; */
        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder setPriority(int i);

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: setTrafficStatsTag(I)Lorg/chromium/net/BidirectionalStream$Builder; */
        @Override // org.chromium.net.BidirectionalStream.Builder
        public Builder setTrafficStatsTag(int i) {
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: setTrafficStatsUid(I)Lorg/chromium/net/BidirectionalStream$Builder; */
        @Override // org.chromium.net.BidirectionalStream.Builder
        public Builder setTrafficStatsUid(int i) {
            return this;
        }
    }
}
