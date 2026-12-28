package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_4_Backend_LLD_DesignPatternsBuilder.BuilderQuery;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_4_Backend_LLD_DesignPatternsBuilder.BuilderMessage.MessageBuilder;

@WithBuilder
public class QueryBuilder {

    private String select;
    private String from;
    private String where;
    private String join;
    private String orderBy;
    private String groupBy;

    private QueryBuilder(Builder builder){
        this.select = builder.select;
        this.from = builder.from;
        this.where = builder.where;
        this.join = builder.join;
        this.orderBy = builder.orderBy;
        this.groupBy = builder.groupBy;
    }

    public static Builder getBuilder() {
        return new Builder();
    }

    public static class Builder {
        private String select;
        private String from;
        private String where;
        private String join;
        private String orderBy;
        private String groupBy;

        public Builder select (String select){
            this.select = select;
            return this;
        }
        public Builder from (String from){
            this.from = from;
            return this;
        }
        public Builder where (String where){
            this.where = where;
            return this;
        }
        public Builder join (String join){
            this.join = join;
            return this;
        }
        public Builder orderBy (String orderBy){
            this.orderBy = orderBy;
            return this;
        }
        public Builder groupBy (String groupBy){
            this.groupBy = groupBy;
            return this;
        }

        public QueryBuilder build () {
            return new QueryBuilder(this);
        }
    }

}
