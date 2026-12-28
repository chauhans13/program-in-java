-- Drop table ppsr_one_time_subscription
drop table if exists ppsr_one_time_subscription;
do $$
declare
x varchar(20);
arr varchar(20)[] := array['ACTIVE','INACTIVE','SUSPENDED','CANCELLED','PREACT1', 'PREACT2','READY_TO_INACTIVE'];
begin raise notice 'Started';

-- Create table ppsr_one_time_subscription

CREATE TABLE if not exists public.ppsr_one_time_subscription (
	ppsr_subscription_id bigint NOT NULL,
	msisdn bigint NOT NULL,
	subscriber_type varchar(128) COLLATE pg_catalog."default",
	product_id varchar(100) COLLATE pg_catalog."default" NOT NULL,
	ruleset_name varchar(128) COLLATE pg_catalog."default",
	activation_date timestamp without time zone,
	deactivation_date timestamp without time zone,
	expiry_date timestamp without time zone,
	service_registry_id varchar(128) COLLATE pg_catalog."default",
	subscription_status varchar(20) COLLATE pg_catalog."default",
	subscription_fee bigint,
	reason varchar(128) COLLATE pg_catalog."default",
	request_type varchar(128) COLLATE pg_catalog."default",
	transaction_id varchar(32) COLLATE pg_catalog."default",
	"source" varchar(20) COLLATE pg_catalog."default",
	bill_cycle_id smallint,
	order_id varchar(32) COLLATE pg_catalog."default",
	channel varchar(128) COLLATE pg_catalog."default",
	master_rule_id varchar(100) COLLATE pg_catalog."default",
	package_mc_id varchar(20) COLLATE pg_catalog."default",
	package_wttx varchar(100) COLLATE pg_catalog."default",
	package_zone_cat varchar(100) COLLATE pg_catalog."default",
	package_zone_id varchar(100) COLLATE pg_catalog."default",
	package_zone_name varchar(100) COLLATE pg_catalog."default",
	sid varchar(50) COLLATE pg_catalog."default",
	is_claim boolean,
	is_mpp boolean,
	package_dormant_type varchar(100) COLLATE pg_catalog."default",
	is_loan_applied boolean,
	keyword varchar(128) COLLATE pg_catalog."default",
	dealer_id varchar(128) COLLATE pg_catalog."default",
	is_opt_in_flag boolean,
	opt_in_confirmation_date timestamp without time zone,
	child_info varchar(500) NULL,
	epc_group_id varchar(50),
	offer varchar(500) COLLATE pg_catalog."default",
	da varchar(100) COLLATE pg_catalog."default",
	ua varchar(100) COLLATE pg_catalog."default",
	ut varchar(100) COLLATE pg_catalog."default",
	created_on timestamp without time zone,
	modified_on timestamp without time zone,
	created_by varchar(10) COLLATE pg_catalog."default",
	modified_by varchar(10) COLLATE pg_catalog."default",
	opt1 varchar(20) COLLATE pg_catalog."default",
	opt2 varchar(20) COLLATE pg_catalog."default",
	opt3 varchar(20) COLLATE pg_catalog."default",
	opt4 varchar(20) COLLATE pg_catalog."default",
	opt5 varchar(20) COLLATE pg_catalog."default",
	mandatory_child_info varchar(1000) COLLATE pg_catalog."default",
	optional_child_info varchar(1000) COLLATE pg_catalog."default",
	donor_msisdn bigint NULL,
	simulator boolean,
	row_id varchar(20),
	sim_id varchar(30),
	short_code varchar NULL,
	bundling_type varchar COLLATE pg_catalog."default",
	external_id varchar COLLATE pg_catalog."default",
	old_transaction_id varchar COLLATE pg_catalog."default",
	uc varchar NULL,
	cvm_quota_details varchar(5000) COLLATE pg_catalog."default",
	standalone_resources varchar(500) COLLATE pg_catalog."default",
	testing_channel varchar(50) COLLATE pg_catalog."default"
)PARTITION BY LIST ("right"((msisdn)::text, 1));


ALTER TABLE public.ppsr_one_time_subscription
    OWNER to enterprisedb;

-- Create partition for ppsr_one_time_subscription
   
for segment in 0..9 loop raise notice 'Segment %',
segment ;

execute FORMAT ('CREATE TABLE public.ppsr_one_time_subscription_segment_%1$s PARTITION OF public.ppsr_one_time_subscription
    FOR VALUES IN (%1$s)
    PARTITION BY LIST (subscription_status)',segment);

execute FORMAT ('ALTER TABLE public.ppsr_one_time_subscription_segment_%1$s
    OWNER to enterprisedb',segment);

	 for i in array_lower(arr, 1) .. array_upper(arr, 1) loop
	  x = arr[i];
	  raise notice 'segment % value % % x %',segment,i,arr[i],x;
	 	execute FORMAT ('CREATE TABLE public.ppsr_one_time_subscription_segment_%1$s_%2$s PARTITION OF public.ppsr_one_time_subscription_segment_%1$s
    		FOR VALUES IN (''%2$s'')', segment,x);
    	execute FORMAT ('ALTER TABLE public.ppsr_one_time_subscription_segment_%1$s_%2$s
    		OWNER to enterprisedb',segment,x);
	 end loop;


end loop;

raise notice 'End';
end;

$$;

-- Drop table ppsr_one_time_subscription_aud

drop table if exists ppsr_one_time_subscription_aud;

-- Kindly change endYear as per your need

do $$
declare
startYear integer := 2024;
endYear integer := 2027;
begin raise notice 'Started';

-- Create table ppsr_one_time_subscription
create table if not exists public.ppsr_one_time_subscription_aud (
    ppsr_subscription_id bigint NOT NULL,
	msisdn bigint NOT NULL,
	subscriber_type varchar(128) COLLATE pg_catalog."default",
	product_id varchar(100) COLLATE pg_catalog."default" NOT NULL,
	ruleset_name varchar(128) COLLATE pg_catalog."default",
	activation_date timestamp without time zone,
	deactivation_date timestamp without time zone,
	expiry_date timestamp without time zone,
	service_registry_id varchar(128) COLLATE pg_catalog."default",
	subscription_status varchar(20) COLLATE pg_catalog."default",
	subscription_fee bigint,
	reason varchar(128) COLLATE pg_catalog."default",
	request_type varchar(128) COLLATE pg_catalog."default",
	transaction_id varchar(32) COLLATE pg_catalog."default",
	"source" varchar(20) COLLATE pg_catalog."default",
	bill_cycle_id smallint,
	order_id varchar(32) COLLATE pg_catalog."default",
	channel varchar(128) COLLATE pg_catalog."default",
	master_rule_id varchar(100) COLLATE pg_catalog."default",
	package_mc_id varchar(20) COLLATE pg_catalog."default",
	package_wttx varchar(100) COLLATE pg_catalog."default",
	package_zone_cat varchar(100) COLLATE pg_catalog."default",
	package_zone_id varchar(100) COLLATE pg_catalog."default",
	package_zone_name varchar(100) COLLATE pg_catalog."default",
	sid varchar(50) COLLATE pg_catalog."default",
	is_claim boolean,
	is_mpp boolean,
	package_dormant_type varchar(100) COLLATE pg_catalog."default",
	is_loan_applied boolean,
	keyword varchar(128) COLLATE pg_catalog."default",
	dealer_id varchar(128) COLLATE pg_catalog."default",
	is_opt_in_flag boolean,
	opt_in_confirmation_date timestamp without time zone,
	child_info varchar(500) NULL,
	epc_group_id varchar(50),
	offer varchar(500) COLLATE pg_catalog."default",
	da varchar(100) COLLATE pg_catalog."default",
	ua varchar(100) COLLATE pg_catalog."default",
	ut varchar(100) COLLATE pg_catalog."default",
	created_on timestamp without time zone,
	modified_on timestamp without time zone,
	created_by varchar(10) COLLATE pg_catalog."default",
	modified_by varchar(10) COLLATE pg_catalog."default",
	opt1 varchar(20) COLLATE pg_catalog."default",
	opt2 varchar(20) COLLATE pg_catalog."default",
	opt3 varchar(20) COLLATE pg_catalog."default",
	opt4 varchar(20) COLLATE pg_catalog."default",
	opt5 varchar(20) COLLATE pg_catalog."default",
	mandatory_child_info varchar(1000) COLLATE pg_catalog."default",
	optional_child_info varchar(1000) COLLATE pg_catalog."default",
	donor_msisdn bigint NULL,
	simulator boolean,
	row_id varchar(20),
	sim_id varchar(30),
	short_code varchar NULL,
	bundling_type varchar COLLATE pg_catalog."default",
	external_id varchar COLLATE pg_catalog."default",
	old_transaction_id varchar COLLATE pg_catalog."default",
	uc varchar NULL,
	cvm_quota_details varchar(5000) COLLATE pg_catalog."default",
	standalone_resources varchar(500) COLLATE pg_catalog."default",
	testing_channel varchar(50) COLLATE pg_catalog."default",
    rev integer NOT NULL,
    revtype smallint
) partition by range (date_part('year' :: text, modified_on));



ALTER TABLE public.ppsr_one_time_subscription_aud
    OWNER to enterprisedb;


-- Creating partitions of table for end year
 for year in startYear..endYear loop raise notice 'Year %',
year ;

execute FORMAT ('CREATE TABLE public.ppsr_one_time_subscription_aud_%1$s PARTITION OF public.ppsr_one_time_subscription_aud
    FOR VALUES FROM (%1$s) TO (%2$s) PARTITION BY RANGE (date_part(''month''::text, modified_on))',year,year + 1);

execute FORMAT ('ALTER TABLE public.ppsr_one_time_subscription_aud_%1$s
    		OWNER to enterprisedb',year);

for month in 1..12 loop
raise notice 'Month %', month ;
execute FORMAT ('CREATE TABLE public.ppsr_one_time_subscription_aud_%1$s_%2$s PARTITION OF public.ppsr_one_time_subscription_aud_%1$s
    FOR VALUES FROM (%2$s) TO (%3$s) PARTITION BY RANGE (date_part(''day''::text, modified_on))',year,month,month + 1);
execute FORMAT ('ALTER TABLE public.ppsr_one_time_subscription_aud_%1$s_%2$s
    		OWNER to enterprisedb',year,month);

for day in 1..31 loop
raise notice 'Day %', day ;
execute FORMAT ('CREATE TABLE public.ppsr_one_time_subscription_aud_%1$s_%2$s_%3$s PARTITION OF public.ppsr_one_time_subscription_aud_%1$s_%2$s
    FOR VALUES FROM (%3$s) TO (%4$s)',year,month,day,day + 1);
execute FORMAT ('ALTER TABLE public.ppsr_one_time_subscription_aud_%1$s_%2$s_%3$s
    		OWNER to enterprisedb',year,month,day);


end loop;
end loop;
end loop;

raise notice 'End';
end;

$$;


