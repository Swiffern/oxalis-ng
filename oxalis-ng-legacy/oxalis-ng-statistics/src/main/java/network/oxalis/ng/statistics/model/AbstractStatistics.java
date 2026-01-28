/*
 * Copyright 2010-2018 Norwegian Agency for Public Management and eGovernment (Difi)
 *
 * Licensed under the EUPL, Version 1.1 or – as soon they
 * will be approved by the European Commission - subsequent
 * versions of the EUPL (the "Licence");
 *
 * You may not use this work except in compliance with the Licence.
 *
 * You may obtain a copy of the Licence at:
 *
 * https://joinup.ec.europa.eu/community/eupl/og_page/eupl
 *
 * Unless required by applicable law or agreed to in
 * writing, software distributed under the Licence is
 * distributed on an "AS IS" basis,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either
 * express or implied.
 * See the Licence for the specific language governing
 * permissions and limitations under the Licence.
 */

package network.oxalis.ng.statistics.model;

import network.oxalis.ng.api.model.AccessPointIdentifier;
import network.oxalis.ng.api.model.Direction;
import network.oxalis.ng.statistics.api.ChannelId;
import network.oxalis.ng.statistics.api.CountryCode;
import network.oxalis.ng.statistics.api.RawStatistics;
import network.oxalis.vefa.peppol.common.model.DocumentTypeIdentifier;
import network.oxalis.vefa.peppol.common.model.ProcessIdentifier;

import java.time.Instant;
import java.util.Date;

/**
 * Basic collection of statistics held for a given transmission
 *
 * @author steinar
 *         Date: 25.03.13
 *         Time: 14:09
 */
abstract class AbstractStatistics implements RawStatistics {

    AccessPointIdentifier sendingAccessPointIdentifier;

    AccessPointIdentifier receivingAccessPointIdentifier;

    Instant date;

    Direction direction;

    DocumentTypeIdentifier peppolDocumentTypeId;

    ChannelId channelId;

    ProcessIdentifier processIdentifier;

    CountryCode sendingEndUserCountryCode;

    CountryCode receivingEndUserCountryCode;

    AbstractStatistics(AbstractBuilder abstractBuilder) {
        this.processIdentifier = abstractBuilder.peppolProcessTypeId;
        this.peppolDocumentTypeId = abstractBuilder.peppolDocumentTypeId;
        this.sendingAccessPointIdentifier = abstractBuilder.sendingAccessPointIdentifier;
        this.receivingAccessPointIdentifier = abstractBuilder.receivingAccessPointIdentifier;
        this.date = abstractBuilder.date;
        this.direction = abstractBuilder.direction;
        this.channelId = abstractBuilder.channelId;
        this.sendingEndUserCountryCode = abstractBuilder.sendingEndUserCountryCode;
        this.receivingEndUserCountryCode = abstractBuilder.receivingEndUserCountryCode;
    }

    public Direction getDirection() {
        return direction;
    }

    public Instant getDate() {
        return date;
    }

    public AccessPointIdentifier getSendingAccessPointIdentifier() {
        return sendingAccessPointIdentifier;
    }

    public AccessPointIdentifier getReceivingAccessPointIdentifier() {
        return receivingAccessPointIdentifier;
    }

    public DocumentTypeIdentifier getDocumentTypeIdentifier() {
        return peppolDocumentTypeId;
    }

    public ChannelId getChannelId() {
        return channelId;
    }

    public ProcessIdentifier getProcessIdentifier() {
        return processIdentifier;
    }

    public CountryCode getSendingEndUserCountryCode() { return sendingEndUserCountryCode; }

    public CountryCode getReceivingEndUserCountryCode() { return  receivingEndUserCountryCode; }

    protected static abstract class AbstractBuilder<T extends AbstractBuilder, B> {

        AccessPointIdentifier sendingAccessPointIdentifier;

        AccessPointIdentifier receivingAccessPointIdentifier;

        Instant date = Instant.now();

        Direction direction;

        DocumentTypeIdentifier peppolDocumentTypeId;

        ProcessIdentifier peppolProcessTypeId;

        ChannelId channelId;

        CountryCode sendingEndUserCountryCode;

        CountryCode receivingEndUserCountryCode;

        public T date(Instant dt) {
            this.date = dt;
            return getThis();
        }

        public T sendingAccessPointIdentifier(AccessPointIdentifier accessPointIdentifier) {
            this.sendingAccessPointIdentifier = accessPointIdentifier;
            return getThis();
        }

        public T receivingAccessPointIdentifier(AccessPointIdentifier accessPointIdentifier) {
            this.receivingAccessPointIdentifier = accessPointIdentifier;
            return getThis();
        }

        public T direction(Direction direction) {
            this.direction = direction;
            return getThis();
        }

        public T outbound() {
            this.direction = Direction.OUT;
            return getThis();
        }

        public T inbound() {
            this.direction = Direction.IN;
            return getThis();
        }

        public T documentType(DocumentTypeIdentifier peppolDocumentTypeId) {
            this.peppolDocumentTypeId = peppolDocumentTypeId;
            return getThis();
        }

        public T profile(ProcessIdentifier processIdentifier) {
            this.peppolProcessTypeId = processIdentifier;
            return getThis();
        }

        public T channel(ChannelId channelId) {
            this.channelId = channelId;
            return getThis();
        }

        public T sendingEndUserCountryCode(CountryCode countryCode) {
            this.sendingEndUserCountryCode = countryCode;
            return getThis();
        }

        public T receivingEndUserCountryCode(CountryCode countryCode) {
            this.receivingEndUserCountryCode = countryCode;
            return getThis();
        }

        protected void checkRequiredFields() {

            if (direction == null) {
                throw new IllegalStateException("Must specify the direction of the message");
            }

            if (direction.toString().equals("IN") && sendingAccessPointIdentifier == null) {
                throw new IllegalStateException("Identity of sending access point required");
            }

            if (direction.toString().equals("OUT") && receivingAccessPointIdentifier == null) {
                throw new IllegalStateException("Identity of receiving access point required");
            }

            if (peppolDocumentTypeId == null) {
                throw new IllegalStateException("Document type required");
            }
            if (peppolProcessTypeId == null) {
                throw new IllegalStateException("Process id/profile id required");
            }

            if (date == null) {
                throw new IllegalStateException("Date (period) required");
            }

            if(sendingEndUserCountryCode == null) {
                throw  new IllegalStateException("Country code of sending end user required");
            }
        }

        public abstract B build();

        protected abstract T getThis();
    }
}
